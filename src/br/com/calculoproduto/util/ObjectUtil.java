package br.com.calculoproduto.util;

import java.math.BigDecimal;

public class ObjectUtil {

	public static boolean isStringPreenchida(String a) {
		return a != null && !a.isBlank() && !a.isEmpty();
	}

	public static String formatarDecimal(BigDecimal valor) {
		if (valor == null) {
			return "";
		}

		return valor.toPlainString().replace('.', ',');
	}
}
