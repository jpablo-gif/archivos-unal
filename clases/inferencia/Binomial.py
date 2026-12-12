import math
import matplotlib.pyplot as plt


class Binomial:

    def __init__(self, n: int, p: float, x: int = 0):
        self.x = x
        self.n = n
        self.p = p

    def calcular(self, x: int = None) -> float:
        k = self.x if x is None else x
        return (math.comb(self.n, k) * self.p**k) * ((1 - self.p) ** (self.n - k))

    def graficar(self):
        # 1. Dominio completo de la distribución: k va desde 0 hasta n
        valores_k = list(range(self.n + 1))

        # 2. Calculamos P(X = k) para cada punto de la función usando calcular()
        probabilidades = [self.calcular(k) for k in valores_k]

        # 3. Creación de la figura
        plt.figure(figsize=(10, 5))

        # Resaltamos en un color distinto el valor self.x que configuraste
        colores = [
            "#ff7f0e" if k == self.x else "#1f77b4" for k in valores_k
        ]

        # Gráfica de barras (si n es grande quitamos el borde negro para que se vea limpio)
        plt.bar(
            valores_k,
            probabilidades,
            color=colores,
            edgecolor="black" if self.n <= 50 else "none",
            width=0.8 if self.n <= 50 else 1.0,
        )

        # 4. Ajuste dinámico de marcas en el eje X
        # Si n es pequeño (<= 30) muestra todos los números; si es más grande, se ajusta automáticamente
        if self.n <= 30:
            plt.xticks(valores_k)

        # Deja un margen a los lados
        plt.xlim(-0.8, self.n + 0.8)

        # Escala el eje Y proporcionalmente a la barra más alta
        plt.ylim(0, max(probabilidades) * 1.15)

        # Detalles estéticos y etiquetas
        plt.title(
            f"Distribución Binomial Completa (n={self.n}, p={self.p})",
            fontsize=13,
            fontweight="bold",
        )
        plt.xlabel("Número de éxitos (k)", fontsize=11)
        plt.ylabel("Probabilidad P(X = k)", fontsize=11)
        plt.grid(axis="y", linestyle="--", alpha=0.5)

        # Leyenda que muestra la probabilidad del 'x' actual
        prob_actual = self.calcular()
        plt.axhline(0, color="black", linewidth=0.8)
        plt.plot(
            [],
            [],
            " ",
            label=f"Valor x seleccionado = {self.x}\nP(X={self.x}) = {prob_actual:.4f}",
        )
        plt.legend(loc="upper right")

        plt.tight_layout()
        plt.show()  # <-- LÍNEA AGREGADA: Muestra la ventana de la gráfica


if __name__ == "__main__":
    a = int(input("elija su valor n \n"))
    b = float(input("elija su valor p\n"))
    c = int(input("elija su valor x\n"))

    binomial = Binomial(a, b, c)
    print(f"\nResultado P(X={c}): {binomial.calcular(c)}")
    binomial.graficar()