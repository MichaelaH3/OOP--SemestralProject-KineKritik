KineKritik - Michaela Hojová, ID: 127162


Zámerom môjho projektu je realizácia aplikácie – KineKritik slúžiacej na hodnotenie filmov zvolených kategórií, ktorej cieľom je uľahčiť používateľovi výber filmu na zhliadnutie na základe predchádzajúceho hodnotenia používateľov. Používateľ sa môže prihlásiť ako „bežný používateľ“, „milovník filmov“ alebo „filmový kritik“ , pričom každý z nich má do istej miery modifikovaný spôsob a váhu jeho hodnotenia.  Filmy budú rozdelené do niekoľkých kategórií podľa žánru napr. komédia, horor, animovaný film. Používateľ prihlásený ako „bežný používateľ“ a  „milovník filmov“ budú môcť hodnotiť film ako celok, pričom „milovník filmov“ má oproti bežnému používateľovi dvojnásobnú váhu hlasu. Používateľ prihlásený ako „filmový kritik“ hodnotí film z hľadiska, ktoré spadá pod jeho špecializáciu, teda napr. „grafický kritik“ hodnotí grafickú stránku filmu a podobne. Váha jeho hlasu je tiež vyššia. Na základe celkového hodnotenia všetkých používateľov budú generované rebríčky podľa počtu bodov, ktoré budú priebežne aktualizované. Rebríčky budú následne vypísané vo forme niekoľkých najlepších poprípade niekoľkých najhorších filmov celkovo alebo len v určitej kategórii. Spôsob výpisu môže byť teda rôzny. Čo sa týka simulácie hlasovania resp. hodnotenia, bude pravdepodobne možné zvoliť počet hlasujúcich v reálnom čase a ostatných, ktorých hodnotenia budú v systéme generované náhodne.





Dokumentácia – KineKritik (predbežná verzia projektu)

Predbežná verzia je spustiteľná, simulácia volenia je zatiaľ automatická, bez prítomnosti admina a prihlasovania.

Je tu prítomných niekoľko hierarchií, napr. hierarchia používateľov – AverageUser, FilmLover, FilmCritic (GraphicsCritic, SoundCritic, ActingCritic), v podtriedach tejto hierarchie sú prekonávané metódy get_strenght_of_vote() / vote() / vote_with_tickets(). Ďalšou hierarchiou je napr. hierarchia filmov, kde je prekonávaná metóda add_title().
Používatelia sú schopní hlasovať za určitý film, pričom používatelia typu FilmCritic sú schopní aj hodnotiť vybraný film podľa ich špecializácie (pomocou rôznych stratégií). 

Polymorfizmus by mal byť prítomný napr. v hierarchii Film, napr. pri metóde add_title(), alebo tiež rozhranie Votes definuje spoločné metódy, ktoré majú všetky filmy. Tiež v hierarchii používateľov je polymorfizmus prítomný napr. pri metódach vote() alebo vote_with_ticket(). Teda pri volaní týchto funkcií v maine (trieda KineKritk) sa pre každý objekt vyvolá jeho vlastná metóda.

Agregácia je implementovaná v hierarchii používateľov, kde atribútom každého používateľa je special_vote typu SpecialVote, ktorý nie je len obyčajná premenná ale je samostatnou triedou. Sú 3 typy týchto special_vote tried a to – BronzeSpecialVote, SilverSpecialVote, GoldenSpecialVote, ktoré sú priradené používateľom v setupe – SpecialVoteSetup. Tieto špeciálne hlasy umožňujú iný spôsob hlasovania (Bronze – defaultné hlasovanie, Silver – zvyšuje váhu hlasu o 1, Golden – znásobuje váhu hlasu 5 krát)

GUI je implementované v triede Graphics a je oddelené od aplikačnej logiky.




 
