// =====================================================================
// Ejercicio 2: Cargar diccionarios de entidades
// =====================================================================

/**
 * Responsable de cargar colecciones de entidades nombradas desde archivos.
 *
 * Un diccionario es un archivo de texto plano donde cada línea contiene
 * el nombre de una entidad conocida del mismo tipo.
 *
 * Ejemplo — data/people.txt:
 *   Martin Odersky
 *   Alan Turing
 *   Ada Lovelace
 *
 * Ejemplo — data/languages.txt:
 *   Scala
 *   Python
 *   Haskell
 */
object Dictionary {

  /**
   * Lee un archivo de diccionario y crea una lista de entidades del tipo indicado.
   *
   * @param filePath   ruta al archivo de diccionario (ej: "data/people.txt")
   * @param entityType tipo de entidad: "Person", "University", "ProgrammingLanguage", etc.
   * @return lista de NamedEntity del tipo correspondiente
   *
   * TODO (Ejercicio 2): Implementar este método.
   *
   *   Pasos sugeridos:
   *     1. Leer las líneas del archivo
   *     2. Para cada línea, crear la instancia de la clase correcta
   *     3. Retornar la lista de entidades creadas
   *
   *   Para crear la clase correcta según el tipo se puede usar match:
   *
   */
  def loadFromFile(filePath: String, entityType: String): List[NamedEntity]  = {
    val content = FileIO.readLines(filePath)
    content.map { elem => matchClass(entityType, elem)}
  }
  def matchClass(entityType: String, name: String): NamedEntity =  entityType match {
    case "Person"               => new Person(name)
    case "Organization"         => new Organization(name)
    case "University"           => new University(name)
    case "Place"                => new Place(name)
    case "Technology"           => new Technology(name)
    case "ProgrammingLanguage" => new ProgrammingLanguage(name)
  }

  /**
   * Carga todos los diccionarios disponibles y combina sus entidades.
   *
   * @return lista con todas las entidades de todos los diccionarios
   *
   * TODO (Ejercicio 2): Implementar este método.
   *
   */
  def loadAll(): List[NamedEntity] = {
    // Lista de todos los diccionarios (data)
    val allDictionaries = 
      List("./data/languages.txt", "./data/organizations.txt","./data/people.txt",
      "./data/places.txt", "./data/universities.txt")

    allDictionaries.flatMap { path => 
      path match {
        case "./data/languages.txt" => loadFromFile(path, "ProgrammingLanguage")
        case "./data/people.txt" => loadFromFile(path, "Person")
        case "./data/organizations.txt" => loadFromFile(path, "Organization")
        case "./data/universities.txt" => loadFromFile(path, "University")
        case "./data/places.txt" => loadFromFile(path, "Place")
        }
    }
  }
}
