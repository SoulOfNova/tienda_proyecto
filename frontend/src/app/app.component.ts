import { Component, OnInit, inject, signal } from '@angular/core';
import { ProductoService } from './services/producto.service';
import { Producto } from './interface/producto';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-root',
  imports: [FormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {

  private productoService = inject(ProductoService);

  productos = signal<Producto[]>([]);

  nuevoProducto: Producto = {
    nombrePeluche: '',
    categoria: '',
    precio: 0,
    stockDisponible: 0,
    largo: '',
    ancho: ''
  };

  guardarProducto(): void{
    this.productoService.crearProducto(this.nuevoProducto).subscribe({
      next:() =>{

        this.cargarProductos();
        this.nuevoProducto = {
          nombrePeluche: '',
          categoria: '',
          precio: 0,
          stockDisponible: 0,
          largo: '',
          ancho: ''
        };
      },
      error: (err) => console.error('Error al crear producto', err)
    });
  }

  ngOnInit(): void {
    this.cargarProductos();
  }

  cargarProductos(): void {

    this.productoService.listarProductos().subscribe({
      next: (datos) => {
        this.productos.set(datos);
      },
      error: (err) => {
        console.error('Error al traer los productos:', err);
      }
    });
  }
}