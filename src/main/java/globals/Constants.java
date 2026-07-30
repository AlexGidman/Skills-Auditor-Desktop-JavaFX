package globals;

import domain.interfaces.HashAlgorithm;
import domain.utility.PBKDF2;

public class Constants {
    public static final String VIEW_PATH = "/views/";
    public static final String CSS_FILE = "/css/style.css";
    public static final HashAlgorithm DEFAULT_HASH_ALGORITHM = new PBKDF2();
}
