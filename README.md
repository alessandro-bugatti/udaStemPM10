# udaStemPM10 — LineChart Demo

Applicazione JavaFX (Java 21, JavaFX 21.0.6) che dimostra l'uso della classe `LineChart`.

## La classe `LineChart`

### Struttura dati

`LineChart` visualizza dati come punti collegati da linee. Il modello è a due livelli:

```
LineChart
 └── ObservableList<XYChart.Series<X,Y>>    ← una voce per ogni linea
       └── ObservableList<XYChart.Data<X,Y>> ← i singoli punti (x, y)
```

Quindi, per ogni serie (linea) si definisce una lista di punti. 
Il grafico aggiorna automaticamente la visualizzazione quando 
si modificano queste liste.

### Dichiarazione in FXML

Gli assi si dichiarano come figli del tag `<LineChart>`. `NumberAxis` gestisce valori
numerici con scala automatica:

```xml
<LineChart fx:id="lineChart">
    <xAxis><NumberAxis label="Tempo" /></xAxis>
    <yAxis><NumberAxis label="Valore" /></yAxis>
</LineChart>
```

Nel controller il riferimento si inietta con `@FXML`:

```java
@FXML
private LineChart<Number, Number> lineChart;
```

### Aggiungere una serie di dati

Una `Series` rappresenta una singola linea. Si crea, si popola e si aggiunge al grafico:

```java
XYChart.Series<Number, Number> series = new XYChart.Series<>();
series.setName("Serie casuale"); // nome nella legenda

//Vengono aggiunti 10 punti con valori y casuali (x=0..9, y=0..49)
for (int i = 0; i < 10; i++) {
    series.getData().add(new XYChart.Data<>(i, random.nextInt(50)));
}

lineChart.getData().add(series);   // la linea appare nel grafico
```

### Aggiornamento dinamico

`series.getData()` e `lineChart.getData()` sono `ObservableList`: qualsiasi modifica
si riflette **immediatamente** nell'UI, senza refresh manuali.

**Aggiungere un punto** alla serie corrente (tasto `A`):
```java
series.getData().add(new XYChart.Data<>(x++, random.nextInt(50)));
```

**Aggiungere una nuova serie** indipendente (tasto `S`) — ogni serie riceve
automaticamente un colore diverso nella legenda:
```java
XYChart.Series<Number, Number> newSeries = new XYChart.Series<>();
newSeries.setName("Serie extra");
for (int i = 0; i < 10; i++) {
    newSeries.getData().add(new XYChart.Data<>(i, random.nextInt(50)));
}
lineChart.getData().add(newSeries);
```

**Resettare il grafico** (tasto `R`):
```java
lineChart.getData().clear();       // rimuove tutte le serie e le loro linee
series = new XYChart.Series<>();
series.setName("Nuova serie");
x = 0;
lineChart.getData().add(series);
```

### Tasti interattivi

| Tasto | Azione |
|-------|--------|
| `A`   | Aggiunge un punto casuale alla serie corrente |
| `S`   | Aggiunge una nuova serie di 10 punti casuali |
| `R`   | Resetta il grafico |

---

## Riferimenti

- [Javadoc LineChart](https://openjfx.io/javadoc/21/javafx.controls/javafx/scene/chart/LineChart.html)
- [Javadoc XYChart](https://openjfx.io/javadoc/21/javafx.controls/javafx/scene/chart/XYChart.html)
