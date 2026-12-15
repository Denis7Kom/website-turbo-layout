[Template_System_Architecture.pdf](https://github.com/user-attachments/files/27531038/Template_System_Architecture.pdf)

# VibeShop — Turbo Layout

> **In English.** One checkout for a concert ticket, the artist's record and the merch. No service we knew sold all three together, so we built one.

| | |
|---|---|
| **Team** | Turbo Layout: Denis Komarov (idea, team lead), Ivan Perruolo, Giulio Alessandro Peluso |
| **Context** | Web Software Technologies course, University of Salerno |
| **Stack** | Java, Servlets and JSP on Tomcat 9 (`javax.servlet`), MySQL over JDBC, HTML and CSS |
| **Roles** | Guest, registered customer, administrator |

**Security in the code**

- Every DAO uses `PreparedStatement`: no SQL is built by concatenating user input ([`model/dao`](VibeShop/src/main/java/model/dao)).
- Passwords are hashed with bcrypt through jBCrypt ([`PasswordUtils`](VibeShop/src/main/java/util/PasswordUtils.java)).
- Session and admin access are checked by servlet filters ([`AuthFilter`, `AdminFilter`](VibeShop/src/main/java/filter)).

**Run locally**

1. Install Tomcat 9 and MySQL 8.
2. Import [`VibeShop/db/VIBESHOP_FINAL.sql`](VibeShop/db/VIBESHOP_FINAL.sql). It creates the `vibeshop` database.
3. Create a MySQL user for the app and pass its credentials as `VIBESHOP_DB_USER` and `VIBESHOP_DB_PASSWORD` (see [`README_DAO.md`](VibeShop/README_DAO.md#database-connection)).
4. The JDBC driver and jBCrypt are already in `WEB-INF/lib`. Deploy `VibeShop` to Tomcat and open the home page.

The rest of this README is in Italian.

---


**VibeShop** è un progetto web sviluppato dal gruppo **Turbo Layout** per il corso di **Tecnologie Software per il Web** presso l'Università degli Studi di Salerno.

Il sito nasce come piattaforma e-commerce dedicata al mondo della musica live. L'obiettivo principale è offrire agli utenti un ambiente semplice, moderno e intuitivo dove poter scoprire concerti, artisti e merchandising musicale.

## Componenti del gruppo

- Denis Komarov
- Ivan Perruolo
- Giulio Alessandro Peluso

## Obiettivo del progetto

VibeShop vuole diventare un punto di riferimento per gli utenti interessati alla musica dal vivo.  
La piattaforma permette di esplorare concerti disponibili, consultare le informazioni sugli artisti, cercare prodotti musicali e acquistare merchandising o biglietti attraverso un flusso di navigazione chiaro.

Il progetto combina funzionalità tipiche di un e-commerce con un'identità visiva ispirata all'atmosfera dei concerti: energia, luci, movimento e contenuti musicali.

## Funzionalità principali

### Utente non registrato

L'utente guest può:

- visualizzare i concerti disponibili;
- consultare i dettagli degli artisti;
- ricercare concerti, artisti e merchandising;
- accedere alle pagine di registrazione e login;
- esplorare il catalogo senza finalizzare acquisti.

La registrazione è richiesta per completare un ordine e per contattare l'assistenza.

### Utente registrato

L'utente registrato può:

- aggiungere prodotti al carrello;
- completare l'acquisto;
- visualizzare gli ordini effettuati;
- consultare la cronologia degli acquisti;
- modificare i propri dati personali, tra cui nome, cognome, email, indirizzo di spedizione e metodo di pagamento.

### Amministratore

L'amministratore può:

- aggiungere, modificare ed eliminare concerti;
- gestire il merchandising presente sul sito;
- visualizzare gli ordini per data;
- gestire le richieste di assistenza degli utenti.

## Struttura dei file in Eclipse

La cartella "Sito WEB(Gruppo)" serve solo per configurare Eclipse, i file al suo interno possono subire dei cambiamenti.

## Struttura del sito

Il sito prevede una struttura di navigazione composta da:

- Homepage;
- pagina concerti;
- dettaglio concerto;
- pagina artisti;
- dettaglio artista;
- merchandising;
- dettaglio prodotto;
- ricerca globale;
- carrello;
- checkout;
- login;
- registrazione;
- area personale;
- storico ordini;
- dettaglio ordine;
- area amministratore;
- assistenza.

Il flusso principale porta l'utente dalla homepage alla consultazione di concerti, artisti e prodotti, fino all'aggiunta al carrello e alla finalizzazione dell'acquisto.

## Base di dati

Il progetto prevede una base di dati strutturata tramite schema Entità-Relazione.  
Le entità principali sono:

- Utente;
- Ordine;
- Dettaglio_Ordine;
- Prodotto;
- Artista;
- Concerto.

Le relazioni principali permettono di collegare utenti e ordini, ordini e dettagli d'ordine, prodotti e artisti, concerti e artisti. Questa struttura consente di gestire sia la parte e-commerce sia la parte informativa legata agli eventi musicali.

## Layout

Il layout del sito è stato progettato tramite wireframe delle pagine principali:

- Homepage;
- pagina artista;
- pagina prodotto o concerto;
- carrello e checkout.

La homepage include una hero section con messaggio principale e call to action.  
Le pagine prodotto e concerto contengono informazioni dettagliate, prezzo, descrizione, disponibilità e azioni per l'acquisto.  
Il carrello e il checkout guidano l'utente verso la conferma dell'ordine.

## Tema grafico

Lo stile grafico scelto è moderno, pulito e orientato alla musica live.  
L'interfaccia deve trasmettere energia senza diventare troppo pesante o confusa.

Il design si ispira a siti moderni con uno stile chiaro e ordinato, mantenendo un tono comunicativo diretto, informale e adatto a un pubblico giovane, ma allo stesso tempo professionale per un contesto e-commerce.

## Palette colori

| Ruolo | Colore | HEX |
|---|---:|---:|
| Colore primario | Viola tenue | `#6A5ACD` |
| Colore secondario | Rosa | `#FF8FBF` |
| Sfondo principale | Grigio chiarissimo | `#F7F7FA` |
| Sfondo alternativo | Bianco | `#FFFFFF` |
| Testo principale | Grigio molto scuro | `#1E1E1E` |
| Testo secondario | Grigio medio | `#7A7A7A` |
| Bordi / Divider | Grigio chiaro | `#E5E5E5` |

La combinazione di viola e rosa richiama le luci dei concerti, mentre gli sfondi chiari mantengono l'interfaccia leggibile e ordinata.

## Tecnologie utilizzate

- HTML
- CSS
- Java
- JSP
- Servlet
- Database relazionale

## Stato del progetto

La versione universitaria del progetto è stata completata e presentata all'esame di Tecnologie Software per il Web.  
Il repository conserva la versione stabile del lavoro svolto dal gruppo Turbo Layout e può essere utilizzato come base per ulteriori miglioramenti.

Sviluppi futuri previsti:

- refactoring del codice e della struttura dei package;
- miglioramento della configurazione locale e della documentazione di setup;
- hardening della sicurezza applicativa;
- preparazione di una versione più adatta a portfolio, demo pubblica o possibile riuso commerciale.

## Licenza

Progetto realizzato a scopo didattico.