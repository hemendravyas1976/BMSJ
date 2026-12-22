import api from "./http";
import type {Customer,CustomerRequest,PageResponse} from "../types/customer";
export async function getCustomers(search="",page=0,size=10){const r=await api.get<PageResponse<Customer>>("/customers",{params:{search:search||undefined,page,size}});return r.data;}
export async function createCustomer(data:CustomerRequest){return (await api.post<Customer>("/customers",data)).data;}
export async function updateCustomer(id:number,data:CustomerRequest){return (await api.put<Customer>(`/customers/${id}`,data)).data;}
export async function deleteCustomer(id:number){await api.delete(`/customers/${id}`);}
