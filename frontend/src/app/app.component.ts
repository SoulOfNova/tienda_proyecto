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

  imagenPreview = signal<string | null>(null);
  arrastrando = signal(false);
  archivoSeleccionado: File | null = null;

  nuevoProducto: Producto = {
    nombrePeluche: '',
    categoria: '',
    precio: 0,
    stockDisponible: 0,
    largo: '',
    ancho: ''
  };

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

  guardarProducto(): void {
    this.productoService.crearProducto(this.nuevoProducto).subscribe({
      next: (productoGuardado) => {
        // Si hay una foto seleccionada y el backend devolvió el ID, la subimos
        if (this.archivoSeleccionado && productoGuardado.idProductos) {
          this.productoService.subirImagen(productoGuardado.idProductos, this.archivoSeleccionado).subscribe({
            next: () => {
              this.finalizarGuardado();
            },
            error: (err) => {
              console.error('Error al subir imagen:', err);
              this.finalizarGuardado();
            }
          });
        } else {
          this.finalizarGuardado();
        }
      },
      error: (err) => console.error('Error al crear producto', err)
    });
  }

  private finalizarGuardado(): void {
    this.cargarProductos();
    this.nuevoProducto = {
      nombrePeluche: '',
      categoria: '',
      precio: 0,
      stockDisponible: 0,
      largo: '',
      ancho: ''
    };
    this.imagenPreview.set(null);
    this.archivoSeleccionado = null;
  }

  borrarProducto(id?: number): void {
    if (!id || !confirm('¿Seguro que quieres eliminar este peluche?')) return;

    this.productoService.eliminarProducto(id).subscribe({
      next: () => {
        this.cargarProductos();
      },
      error: (err) => {
        alert('No se puede eliminar el producto por estar asociado a un pedido.');
        console.error('Error al eliminar', err);
      }
    });
  }

  onDragOver(event: DragEvent): void {
    event.preventDefault();
    this.arrastrando.set(true);
  }

  onDragLeave(event: DragEvent): void {
    event.preventDefault();
    this.arrastrando.set(false);
  }

  onDrop(event: DragEvent): void {
    event.preventDefault();
    this.arrastrando.set(false);

    const archivo = event.dataTransfer?.files[0];
    if (archivo) {
      this.procesarImagen(archivo);
    }
  }

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const archivo = input.files?.[0];
    if (archivo) {
      this.procesarImagen(archivo);
    }
  }

  private procesarImagen(archivo: File): void {
    if (!archivo.type.startsWith('image/')) {
      alert('Por favor selecciona un archivo de imagen.');
      return;
    }

    this.archivoSeleccionado = archivo;

    const reader = new FileReader();
    reader.onload = () => {
      this.imagenPreview.set(reader.result as string);
    };
    reader.readAsDataURL(archivo);
  }
}