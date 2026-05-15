# Uda Stem Sostenibilità ambientale

## Valori dei PM10 a Brescia

Scopo di questo progetto è quello di realizzare un'applicazione JavaFX che mostri un grafico a linee con dati reali, 
riguardanti l'andamento dei PM10 nel comune di Brescia. 

### Dati
I dati sono disponibili in formato CSV al seguente link:

https://www.dati.lombardia.it/Ambiente/Dati-sensori-aria/nicp-bhqi/about_data

dove vengono resi disponibili da ARPA Lombardia, 
raccolti da una rete di sensori distribuiti sul territorio.

Nella cartella di progetto sono presenti due file CSV di esempio, 
con dati reali, uno dei quali contiene la lista di tutti i sensori presenti in Lombardia,
mentre l'altro contiene i dati dei PM10 raccolti dai tre sensori presenti a Brescia.

### Requisiti
- L'applicazione deve mostrare un grafico a linee con l'andamento dei PM10 nei tre sensori di Brescia.
- Il grafico deve avere un asse X che rappresenta il tempo (data e ora) e un asse Y che rappresenta i valori di PM10.
- I dati devono essere letti dai file CSV e visualizzati correttamente nel grafico.
- Siccome i dati sono numerosi, sarà necessario pensare a qualche meccanismo per ridurne la quantità, ad esempio mostrando solo un intervallo di tempo limitato o facendo una media dei valori.
- I dati forniti come esempio possono essere usati come base per l'applicazione, ma nulla vieta di scaricarne altri dal sito di ARPA Lombardia, per mostrare altre informazioni che si ritengono interessanti.

### Consegna
- Il progetto deve essere consegnato su GitHub, con un README che spieghi come eseguire l'applicazione e descriva brevemente il funzionamento.
- Il codice deve essere ben organizzato e commentato, con una chiara separazione tra la logica di lettura dei dati, la logica di visualizzazione e il controller JavaFX.
- Il progetto deve essere compilabile ed eseguibile senza errori, e deve mostrare correttamente il grafico con i dati dei PM10.
- Dovrà anche essere preparata una presentazione (una breve demo con, opzionalmente, delle slide) che illustri il funzionamento dell'applicazione e le scelte progettuali fatte.
- La scadenza per la consegna è il 29 maggio 2026.
- Il progetto sarà valutato in base alla bontà delle scelte sul tema affrontato, alla correttezza e all'interfaccia grafica del programma consegnato, e alla capacità di esporre il lavoro svolto. Verrà inoltre apprezzata l'originalità nell'approccio alla visualizzazione dei dati e nella gestione della quantità di informazioni da mostrare.