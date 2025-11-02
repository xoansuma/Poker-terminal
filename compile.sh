#!/bin/bash
echo "🔨 Compilando proyecto Poker con packages..."

# Crear directorio para clases compiladas si no existe
mkdir -p bin

echo "📦 Compilando código fuente (src/)..."
javac -d bin src/*.java

if [ $? -ne 0 ]; then
    echo "❌ Error compilando código fuente"
    exit 1
fi

echo "🧪 Compilando tests..."
javac -d bin -cp bin tests/*.java

if [ $? -ne 0 ]; then
    echo "❌ Error compilando tests"
    exit 1
fi

echo "✅ Compilación completada exitosamente!"
echo "📁 Archivos compilados en: bin/"
echo ""
echo "🚀 Para ejecutar tests: java -ea -cp bin tests.TestRunner"
echo "🎮 Para ejecutar juego: java -cp bin src.Main"
