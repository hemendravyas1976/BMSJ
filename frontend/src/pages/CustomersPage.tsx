import {useEffect,useState} from "react";
import {Alert,Box,Button,CircularProgress,Dialog,DialogActions,DialogContent,DialogTitle,IconButton,Paper,Stack,Table,TableBody,TableCell,TableContainer,TableHead,TableRow,TextField,Typography} from "@mui/material";
import {Add,DeleteOutline,EditOutlined} from "@mui/icons-material";
import {createCustomer,deleteCustomer,getCustomers,updateCustomer} from "../api/customerApi";
import type {Customer,CustomerRequest} from "../types/customer";
const blank:CustomerRequest={name:"",email:"",phone:"",active:true};
export default function CustomersPage(){
 const [rows,setRows]=useState<Customer[]>([]),[search,setSearch]=useState(""),[loading,setLoading]=useState(true),[error,setError]=useState("");
 const [open,setOpen]=useState(false),[editId,setEditId]=useState<number|null>(null),[form,setForm]=useState<CustomerRequest>(blank),[saving,setSaving]=useState(false);
 async function load(){setLoading(true);setError("");try{setRows((await getCustomers(search)).content);}catch{setError("Could not load customers. Check API and PostgreSQL.");}finally{setLoading(false);}}
 useEffect(()=>{void load();},[]);
 function create(){setEditId(null);setForm(blank);setOpen(true);}
 function edit(c:Customer){setEditId(c.id);setForm({name:c.name,email:c.email,phone:c.phone??"",active:c.active});setOpen(true);}
 async function save(){setSaving(true);setError("");try{if(editId===null)await createCustomer(form);else await updateCustomer(editId,form);setOpen(false);await load();}catch{setError("Save failed. Check required fields and duplicate email.");}finally{setSaving(false);}}
 async function remove(id:number){if(!window.confirm("Delete this customer?"))return;try{await deleteCustomer(id);await load();}catch{setError("Could not delete customer.");}}
 return <Stack spacing={2}>
 <Box display="flex" justifyContent="space-between" alignItems="center"><Box><Typography variant="h4" fontWeight={700}>Customers</Typography><Typography color="text.secondary">Manage customer records</Typography></Box><Button variant="contained" startIcon={<Add/>} onClick={create}>Add customer</Button></Box>
 {error&&<Alert severity="error">{error}</Alert>}
 <Stack direction="row" spacing={1}><TextField size="small" label="Search by name or email" value={search} onChange={e=>setSearch(e.target.value)} onKeyDown={e=>{if(e.key==="Enter")void load();}}/><Button variant="outlined" onClick={()=>void load()}>Search</Button></Stack>
 <TableContainer component={Paper} variant="outlined">{loading?<Box display="flex" justifyContent="center" p={5}><CircularProgress/></Box>:<Table>
 <TableHead><TableRow><TableCell>Name</TableCell><TableCell>Email</TableCell><TableCell>Phone</TableCell><TableCell>Status</TableCell><TableCell align="right">Actions</TableCell></TableRow></TableHead>
 <TableBody>{rows.length===0?<TableRow><TableCell colSpan={5} align="center">No customers found.</TableCell></TableRow>:rows.map(c=><TableRow key={c.id} hover>
 <TableCell>{c.name}</TableCell><TableCell>{c.email}</TableCell><TableCell>{c.phone||"—"}</TableCell><TableCell>{c.active?"Active":"Inactive"}</TableCell>
 <TableCell align="right"><IconButton aria-label="Edit" onClick={()=>edit(c)}><EditOutlined/></IconButton><IconButton aria-label="Delete" color="error" onClick={()=>void remove(c.id)}><DeleteOutline/></IconButton></TableCell>
 </TableRow>)}</TableBody></Table>}</TableContainer>
 <Dialog open={open} onClose={()=>setOpen(false)} fullWidth maxWidth="sm"><DialogTitle>{editId===null?"Add customer":"Edit customer"}</DialogTitle><DialogContent><Stack spacing={2} sx={{pt:1}}>
 <TextField label="Name" required value={form.name} onChange={e=>setForm({...form,name:e.target.value})}/>
 <TextField label="Email" required type="email" value={form.email} onChange={e=>setForm({...form,email:e.target.value})}/>
 <TextField label="Phone" value={form.phone} onChange={e=>setForm({...form,phone:e.target.value})}/>
 </Stack></DialogContent><DialogActions><Button onClick={()=>setOpen(false)}>Cancel</Button><Button variant="contained" disabled={saving||!form.name.trim()||!form.email.trim()} onClick={()=>void save()}>{saving?"Saving...":"Save"}</Button></DialogActions></Dialog>
 </Stack>;
}
