
---

**Comparación entre QuickSort y MergeSort**

**1. Lógica de cada algoritmo:**

- **MergeSort:** Divide el arreglo en mitades recursivamente hasta llegar a sublistas de 1 elemento (caso base). Luego, combina (merge) esas sublistas de forma ordenada, de abajo hacia arriba.
- **QuickSort:** Elige un pivote, particiona el arreglo (menores a la izquierda, mayores a la derecha) y luego aplica recursión en ambas sublistas. El caso base es cuando la lista tiene 0 o 1 elemento.

**2. Diferencias en complejidad temporal:**

| Aspecto | QuickSort | MergeSort |
|---------|-----------|-----------|
| **Mejor caso** | O(n log n) | O(n log n) |
| **Promedio** | O(n log n) | O(n log n) |
| **Peor caso** | **O(n²)** | **O(n log n)** |
| **Espacio** | **O(log n)** (in-place) | **O(n)** (arrays auxiliares) |
| **Estable** | No | Sí |

**3. ¿Cuál usar según la memoria?**

- **Si la entrada cabe completamente en memoria:** **QuickSort** es el adecuado. Es un algoritmo **in-place** (usa muy poca memoria extra, O(log n)) y en la práctica suele ser más rápido que MergeSort. Es ideal para ordenar arreglos en RAM.

- **Si la entrada NO cabe en memoria:** **MergeSort** es el adecuado. Permite **external sorting**, es decir, puede ordenar datos que están en disco dividiéndolos en bloques que sí quepan en memoria, ordenarlos y luego combinarlos secuencialmente. Su acceso secuencial y su complejidad garantizada O(n log n) lo hacen ideal para datos masivos.

**Conclusión:** QuickSort para datos en memoria (más rápido, in-place), MergeSort para datos que no caben en memoria (external sorting, rendimiento predecible).

---

¿Quieres que agregue ejemplos de código o algo más?