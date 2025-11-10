package ro.emanuel;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class RoutesController {
	
	// 1. Ruta pentru salutare
	@GetMapping("/salut")
	public ModelAndView salut(String name) {
		ModelMap model = new ModelMap();
		model.put("name", name);
		return new ModelAndView("salut", model);
	}
	
	// 2. Ruta pentru par/impar
	@GetMapping("/parimpar")
	public ModelAndView parImpar(int numar) {
		ModelMap model = new ModelMap();
		model.put("numar", numar);
		
		String rezultat = (numar % 2 == 0) ? "par" : "impar";
		model.put("rezultat", rezultat);
		
		return new ModelAndView("parimpar", model);
	}
	
	// 3. Ruta pentru inversare text
	@GetMapping("/invers")
	public ModelAndView invers(String text) {
		ModelMap model = new ModelMap();
		model.put("textOriginal", text);
		
		String textInvers = new StringBuilder(text).reverse().toString();
		model.put("textInvers", textInvers);
		
		return new ModelAndView("invers", model);
	}
	
	// 4. Ruta pentru operații matematice
	@GetMapping("/mate")
	public ModelAndView mate(int a, int b, String operatie) {
		ModelMap model = new ModelMap();
		model.put("a", a);
		model.put("b", b);
		model.put("operatie", operatie);
		
		double rezultat = 0;
		String mesaj = "";
		
		switch (operatie.toLowerCase()) {
			case "adunare":
				rezultat = a + b;
				mesaj = "Suma este " + (int)rezultat + ".";
				break;
			case "scadere":
				rezultat = a - b;
				mesaj = "Diferența este " + (int)rezultat + ".";
				break;
			case "inmultire":
				rezultat = a * b;
				mesaj = "Produsul este " + (int)rezultat + ".";
				break;
			case "impartire":
				if (b != 0) {
					rezultat = (double) a / b;
					mesaj = "Câtul este " + rezultat + ".";
				} else {
					mesaj = "Eroare: Împărțire la zero!";
				}
				break;
			default:
				mesaj = "Operație necunoscută. Folosiți: adunare, scadere, inmultire sau impartire.";
		}
		
		model.put("rezultat", rezultat);
		model.put("mesaj", mesaj);
		
		return new ModelAndView("mate", model);
	}
}