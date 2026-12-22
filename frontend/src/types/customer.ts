export interface Customer {id:number;name:string;email:string;phone:string|null;active:boolean;createdAt:string;updatedAt:string}
export interface CustomerRequest {name:string;email:string;phone:string;active:boolean}
export interface PageResponse<T> {content:T[];totalElements:number;totalPages:number;number:number;size:number;first:boolean;last:boolean}
