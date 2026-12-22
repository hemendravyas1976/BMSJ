import {Card,CardContent,Grid,Typography} from "@mui/material";
export default function DashboardPage(){return <>
<Typography variant="h4" fontWeight={700} gutterBottom>Dashboard</Typography>
<Typography color="text.secondary" sx={{mb:3}}>Welcome to the Business Management System.</Typography>
<Grid container spacing={2}>{[["Customer Management","Create, search and maintain customer records."],["Product Management","Next training module: build Product CRUD."],["Technology","Spring Boot · Hibernate · PostgreSQL · React"]].map(([title,desc])=>
<Grid key={title} size={{xs:12,md:4}}><Card variant="outlined"><CardContent><Typography variant="h6" fontWeight={700}>{title}</Typography><Typography color="text.secondary" sx={{mt:1}}>{desc}</Typography></CardContent></Card></Grid>)}</Grid>
</>}
