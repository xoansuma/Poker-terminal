#!/bin/bash

echo "🎮 INICIANDO JUEGO DE POKER TEXAS HOLD'EM"
echo "=========================================="

# Verificar si los archivos compilados existen
if [ ! -d "bin" ]; then
    echo "❌ Error: No se encuentra la carpeta 'bin/'"
    echo "💡 Ejecuta primero: ./compile.sh"
    exit 1
fi

if [ ! -f "bin/src/Main.class" ]; then
    echo "❌ Error: No se encuentra Main.class"
    echo "�� Ejecuta primero: ./compile.sh"
    exit 1
fi

echo ""
echo "🚀 Iniciando juego..."
echo "📂 Classpath: bin"
echo "🎯 Clase principal: src.Main"
echo ""

# Ejecutar el juego
java -cp bin src.Main

# Capturar el código de salida
exit_code=$?

echo ""
echo "=========================================="
if [ $exit_code -eq 0 ]; then
    echo "✅ Juego terminado exitosamente"
else
    echo "❌ Juego terminado con código de error: $exit_code"
fi
