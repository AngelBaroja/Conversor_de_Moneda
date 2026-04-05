# Conversor_de_Moneda

# Descripción de la app
La aplicación que creamos es para Android 12 en adelante y es un conversor de euros a dólares y viceversa, en la cual se puede actualizar el valor de la taza para realizar la conversión.

# Integrantes de grupo: 
_Angel Ricardo Baroja 39137714 
_Matias Corvalan 41221830

# Implementación de MVVM
La aplicación está estructurada en tres capas bien diferenciadas:
Model La clase Conversor representa los datos de la aplicación. Contiene los atributos correspondientes a todos los elementos visuales que pueden cambiar por la interacción del usuario (valor ingresado, resultado, tipo de cambio, etc.).

ViewModel La clase MainActivityViewModel extiende de AndroidViewModel y actúa como puente entre el Model y la View. Contiene un MutableLiveData<Conversor> (llamado conversorMutablee) que encapsula el estado actual de la conversión. Esta clase expone métodos públicos que procesan la lógica de negocio y, cuando corresponde, actualizan el objeto Conversor dentro del MutableLiveData, notificando automáticamente a los observadores.

View MainActivity se encarga exclusivamente de la interfaz gráfica. Al iniciarse, registra un observer sobre el MutableLiveData del ViewModel: cada vez que este reporta un cambio, la Activity actualiza los elementos visuales correspondientes. Los eventos del usuario (como presionar "Convertir a Dólares", "Convertir a Euro" o “Convertir” ) se capturan mediante setOnClickListener, que delegan el procesamiento llamando a los métodos del MainActivityViewModel. La Activity no contiene lógica de negocio.
Flujo general Usuario interactúa → View llama a método del ViewModel → ViewModel procesa y actualiza el MutableLiveData → View observa el cambio y refresca la UI.

