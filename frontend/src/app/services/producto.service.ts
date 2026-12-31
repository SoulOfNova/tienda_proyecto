import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Producto } from '../interface/producto';

@Injectable({
  providedIn: 'root'
})
export class ProductoService {

    private apiUrl = 'http://localhost:8080/api/productos';

    constructor(private http: HttpClient) {}

    listarProductos(): Observable<Producto[]>{
        return this.http.get<Producto[]>(this.apiUrl)
    }

    registrarEntrada(id: number, cantidad: number, motivo: string = "INGRESO"): Observable<Producto>{
        return this.http.post<Producto>(
            `${this.apiUrl}/${id}/entrada?cantidad=${cantidad}&motivo=${motivo}`,
            {}
        )
    }

    crearProducto(producto: Producto): Observable<Producto> {
        return this.http.post<Producto>(this.apiUrl, producto);
    }

    actualizarProducto(id:number, producto : Producto): Observable<Producto>{
        return this.http.put<Producto>(`${this.apiUrl}/${id}`, producto);
    }

    eliminarProducto(id: number): Observable<void>{
        return this.http.delete<void>(`${this.apiUrl}/${id}`);
    }

    subirImagen(id: number, archivo: File): Observable<Producto> {
        const formData = new FormData();
        formData.append('archivo', archivo); 

        return this.http.post<Producto>(`${this.apiUrl}/${id}/imagen`, formData);
    }
}
