// package be.ifapme.commands;
//
// import org.junit.jupiter.api.DisplayName;
// import org.junit.jupiter.api.Test;
//
// import static org.junit.jupiter.api.Assertions.assertEquals;
// import static org.junit.jupiter.api.Assertions.assertTrue;
//
// /*
//  * TÂCHE A : décommente ce fichier quand ta classe CoinCommand existe.
//  * IntelliJ : Ctrl+A puis Ctrl+/   (Mac : Cmd+A puis Cmd+/)
//  */
// class CoinCommandTest {
//
//     @Test
//     @DisplayName("CoinCommand répond Pile ou Face")
//     void pileOuFace() {
//         CoinCommand coin = new CoinCommand(4);
//         for (int i = 0; i < 100; i++) {
//             String result = coin.execute();
//             assertTrue(result.equals("Pile") || result.equals("Face"), "Résultat inattendu : " + result);
//         }
//     }
//
//     @Test
//     @DisplayName("CoinCommand s'affiche « 4 - Pile ou face »")
//     void commandToString() {
//         assertEquals("4 - Pile ou face", new CoinCommand(4).commandToString());
//     }
//
//     @Test
//     @DisplayName("Le gestionnaire affiche et exécute la 4e commande")
//     void managerKnowsTheNewCommand() {
//         CommandManager manager = new CommandManager();
//         manager.add(new HelloCommand(1));
//         manager.add(new DiceCommand(2));
//         manager.add(new CountCommand(3));
//         manager.add(new CoinCommand(4));
//
//         assertEquals("1 - Dire bonjour\n2 - Lancer un dé\n3 - Compter jusqu'à 5\n4 - Pile ou face\n",
//                 manager.menuText());
//         String result = manager.run("4");
//         assertTrue(result.equals("Pile") || result.equals("Face"), "Résultat inattendu : " + result);
//     }
// }
