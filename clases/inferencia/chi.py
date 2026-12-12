import scipy.integrate
import math
import numpy as np
import matplotlib.pyplot as plt

def integrando(x:float,alfa):


    return (x**(alfa-1))*math.exp(-x)



class ChiCuadrado:

    def __init__(self,k: int):
        self.k=k
        self.alfa=k/2
        self.lamda=1/2
        "no entiendo los argumentos del objeto quad"
        self.gamma=scipy.integrate.quad(integrando,0,math.inf,args=(self.alfa,))
        "no entiendo como este se relaciona con el anterior"
        self.gamma_valor= self.gamma[0]
    def funcion(self,x: float):

        if x<0:
            return 0.0

        a=self.alfa
        l=self.lamda
        gamma=self.gamma_valor

        

        return ((l/gamma)*math.exp(-0.5*x))*(0.5*x)**((a)-1)

def graficar_chi_cuadrado(chi2, v):
    # ============================================
    # 🔥 CORAZÓN DE LA SOLUCIÓN: Encontrar el límite automático
    # ============================================
    
    # 1. Buscar en un rango amplio
    x_wide = np.linspace(0, max(50, v * 5), 2000)
    y_wide = [chi2.funcion(xi) for xi in x_wide]
    
    # 2. Calcular área acumulada
    dx = x_wide[1] - x_wide[0]
    acumulado = np.cumsum(y_wide) * dx
    
    # 3. Encontrar donde se alcanza el 99.5% del área total
    indice_99 = np.where(acumulado >= 0.995)[0]
    
    if len(indice_99) > 0:
        x_max = x_wide[indice_99[0]]  # El punto donde está el 99.5%
    else:
        x_max = x_wide[-1]  # Si no se alcanza, usar el máximo
    
    # 4. Agregar un margen del 10%
    x_max *= 1.1
    x_max = max(x_max, 5)  # Mínimo 5 para k pequeñas
    
    # 5. Generar puntos para la gráfica (más densos)
    x = np.linspace(0, x_max, 1000)
    y = [chi2.funcion(xi) for xi in x]
    
    # 6. Graficar
    plt.figure(figsize=(10, 6))
    plt.plot(x, y, 'b-', linewidth=2.5)
    plt.fill_between(x, y, alpha=0.3, color='blue')
    
    # Líneas verticales (opcional)
    media = v
    moda = max(0, v - 2)
    plt.axvline(media, color='green', linestyle='--', linewidth=1.5, label=f'Media = {media:.2f}')
    plt.axvline(moda, color='red', linestyle='--', linewidth=1.5, label=f'Moda = {moda:.2f}')
    
    # Configurar la gráfica
    plt.xlabel('x', fontsize=12)
    plt.ylabel('PDF', fontsize=12)
    plt.title(f'Distribución Chi-Cuadrado (k={v})', fontsize=14)
    plt.legend()
    plt.grid(True, alpha=0.3)
    
    # 👇 ESTO ES LO IMPORTANTE: Siempre muestra la gráfica completa
    plt.xlim(0, x_max)
    plt.ylim(0, max(y) * 1.15)
    
    # Mostrar cuánto se extendió el eje
    print(f"✅ Eje X ajustado a: {x_max:.2f}")
    
    plt.tight_layout()
    plt.show()

if __name__=="__main__":
    v=float(input("elija su k"))
    chi2=ChiCuadrado(k=v)
    z=float(input("elija su x"))
    print(chi2.funcion(z))
    graficar_chi_cuadrado(chi2,v)

    
