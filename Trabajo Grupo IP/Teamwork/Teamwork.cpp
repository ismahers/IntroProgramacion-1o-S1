#include <iostream>

// UO más pequeño 307782
// Nota: para dos de las funciones hemos tenido que modificar ciertos datos del enunciado que no tenían sentido
using std::cout;
using std::endl;
using std::cin;

extern "C" bool IsValidAssembly(int a, int b, int c);

void ControlWithReversedStrings_T2() 
{
	char cadena1[20];
	char cadena2[20];

    cout << "Introduzca una cadena: " << endl;
    cin >> cadena1;

	if ((strlen(cadena1)<10)||(cadena1[2]!=cadena1[7])) {
		cout << "Acceso incorrecto\n" << endl;
		exit(0);
	}

	cout << "Introduzca otra cadena: " << endl;
    cin >> cadena2;

	int longitud = strlen(cadena2);
	char temp;
	for (int i=0; i < longitud/2; i++) {
		temp = cadena2[i];
		cadena2[i] = cadena2[longitud-i-1];
		cadena2[longitud - i - 1] = temp;
	}

	if(strcmp(cadena2,"9n7g4fd1") != 0) {
		cout << "El acceso no fue correcto\n";
		exit(0);
	}
}

void CheckArray_T2() 
{
    uint8_t vector[3];
	unsigned int temp;
    
	for (int i=0; i < 3; i++) {
		cout << "Introduzca el elemento " << i+1 << " del vector." << endl;
		cin >> temp;
		vector[i] = (uint8_t) temp;
	}

    uint8_t resultado = vector[0] & vector[1] & vector[2];
    
    if (resultado != 200) {
        printf("Fallo\n");
        exit(0);
    }
}

void ControlInAsm_T2()
{
	int numero1;
	int numero2;
	int numero3;

	cout << "Introduzca el primer número: " << endl;
	cin >> numero1;

	cout << "Introduzca el segundo número: " << endl;
	cin >> numero2;

	cout << "Introduzca el tercer número: " << endl;
	cin >> numero3;

	/*
	* Nota:
	* Para la primera comprobación, hemos utilizado el valor de los ID[2] bits más bajos del primer número en lugar de los ID[1],
	* esto se debe a que ID[1] es un cero, y con cero bits no se puede formar un número mayor que 108
	*/
	if (!IsValidAssembly(numero1, numero2, numero3)) {
		cout << "Algo salió mal" << endl;
		exit(0);
	}
}

void MaskControl_T2() 
{
	unsigned int numero1;
	unsigned int numero2;

	cout << "Introduzca el primer número entero: " << endl;
	cin >> numero1;

	cout << "Introduzca el segundo número entero: " << endl;
	cin >> numero2;

	unsigned int comprobacion1 = numero1 & 0x00000080;
	if (comprobacion1 != 0) {
		cout << "Acceso erróneo" << endl;
		exit(0);
	}

	unsigned int comprobacion2_1 = numero1 & 0x00000004;
	comprobacion2_1 = comprobacion2_1 >> 2;
	unsigned int comprobacion2_2 = numero2 & 0x00000008;
	comprobacion2_2 = comprobacion2_2 >> 3;
	if (comprobacion2_1 != comprobacion2_2) {
		cout << "Intruso detectado" << endl;
		exit(0);
	}

	/*
	* Nota:
	* Para esta tercera comprobación utilizamos el el valor ID[2] * 100 en lugar de ID[1] * 100 debido a que ID[1]
	* es un cero, por lo que no tendría sentido, siempre se cumpliría
	*/
	unsigned int comprobacion3 = (numero1 & 0xfe000000) + (numero2 & 0x01ffffff);
	if (comprobacion3 <= 7 * 100) {
		cout << "Hubo algún fallo" << endl;
		exit(0);
	}

}

int main()
{
	ControlWithReversedStrings_T2();

	CheckArray_T2();

	ControlInAsm_T2();

	MaskControl_T2();

	cout << "Acceso permitido";

	return 0;
}
