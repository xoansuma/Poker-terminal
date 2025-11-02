#!/bin/bash
echo "🧪 Ejecutando suite de tests..."

echo ""
java -ea -cp bin tests.TestCarta

echo ""
java -ea -cp bin tests.TestBaraja

echo ""
java -ea -cp bin tests.TestPlayer

echo ""
java -ea -cp bin tests.TestDealer

echo ""
java -ea -cp bin tests.TestEvaluadorMano

echo ""
java -ea -cp bin tests.TestJuego

echo ""
echo "🎯 Ejecutando TestRunner (resumen final)..."
java -ea -cp bin tests.TestRunner

echo ""
echo "🏁 Suite de tests completada"
