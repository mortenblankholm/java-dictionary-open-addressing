# java-dictionary-open-addressing
jeg har brugt linær probing til at finde ledige pladser og håndtere kollisoner 
der er brugt lazy deletion ved at lave et deleted object med K,V som null for ikke at stoppe itereringen når vi kigger listen
I `put()`-metoden genbruges den første ledige `DELETED`-plads, som algoritmen møder under søgningen, for at holde tabellen kompakt.
(key.hashCode() & 0x7fffffff) % table.length finder positive indeksværdier og den er tyv stjålet :)
