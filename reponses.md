Q1 c'est la balise <intent-filter> de l'<activity> MainActivity, avec <action android:name="android.intent.action.MAIN" /> et <category android:name="android.intent.category.LAUNCHER" />.
Q2 minSdk = 24
targetSdk = 37
compileSdk = version = 37
minSdk est la version d'Android la plus ancienne supportÃ©e.
targetSdk est la version pour laquelle l'appli a Ã©tÃ© testÃ©e et adaptÃ©e.
compileSdk est la version de l'API utilisÃ©e pour compiler.
Q3 res/mipmap-* contient les icÃ´nes de lancement, en plusieurs versions (mdpi, hdpi, xhdpi, etc.) selon la densitÃ© d'Ã©cran, pour que l'icÃ´ne reste nette sur tous les appareils.

3
CritÃ¨re de validation
Cycle de vie
Tableau de l'atelier 3.1 rempli (dans reponses.md).
ViewModel
La liste filtrÃ©e survit Ã  la rotation ; aucun Context d'activitÃ© dans le ViewModel.
Navigation
Liste â†’ dÃ©tail (extras) â†’ favoris ; titre et annÃ©e affichÃ©s sur le dÃ©tail.
Favoris
Ajout et retrait ; persistance aprÃ¨s redÃ©marrage de l'application.
DÃ©pÃ´t
Tag seance-3 poussÃ©.

## Séance 3 - Atelier 3.1 : Cycle de vie de MainActivity

| Action | Callbacks observés |
| :--- | :--- |
| Lancement de l'application | onCreate, onStart, onResume |
| Bouton Home | onPause, onStop |
| Retour à l'application depuis les applications récentes | onStart, onResume |
| Bouton Retour | onPause, onStop, onDestroy |
| Rotation de l'écran | onPause, onStop, onDestroy, onCreate, onStart, onResume |
