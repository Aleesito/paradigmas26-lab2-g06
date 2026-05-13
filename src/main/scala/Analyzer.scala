// =====================================================================
// Ejercicios 3 y 5: Detección y conteo de entidades
// =====================================================================
import scala.util.matching.Regex

/**
 * Responsable de detectar entidades nombradas en texto libre y
 * producir estadísticas sobre ellas.
 */
object Analyzer {

  /**
   * Detecta las entidades del diccionario que aparecen en el texto dado.
   *
   * @param text       texto a analizar (ej: título o cuerpo de un post)
   * @param dictionary lista de entidades conocidas (cargadas desde los diccionarios)
   * @return lista de entidades cuyo texto aparece en el texto analizado
   *
   * TODO (Ejercicio 3): Implementar este método.
   *
   *   Para cada entidad en el diccionario, verificar si su texto aparece en el
   *   texto del post. Retornar únicamente las entidades que aparecen.
   *
   *   Ejemplo:
   *     text       = "Scala fue creado en EPFL por Martin Odersky"
   *     dictionary = List(
   *                    ProgrammingLanguage("Scala"),
   *                    University("EPFL"),
   *                    Person("Martin Odersky"),
   *                    Person("Ada Lovelace")   ← no aparece en el texto
   *                  )
   *     resultado  = List(
   *                    ProgrammingLanguage("Scala"),
   *                    University("EPFL"),
   *                    Person("Martin Odersky")
   *                  )
   */
  def detectEntities (text: String, dictionary: List [NamedEntity]): List[NamedEntity] = {

    dictionary.filter { entity =>

      val escapedText = java.util.regex.Pattern.quote(entity.text)

      // Filtro el diccionario conservando solo las entidades que aparecen el texto.
      val regex = s" (?i) (?<!\\w) $escapedText(?!\\w)".r

      // (?i) hace que la comparación sea case insensitive
      // \\b marca los límites de la palabra
      // .r es el metodo usado para convertir la string en un regex
      // (?<!\w) significa "que no tenga una letra/número a la izquierda"
      // (?!\w) significa "que no tenga una letra/número a la derecha"

      regex.findFirstIn(text).isDefined
    }
  }

  /**
   * Cuenta cuántas entidades de cada tipo fueron detectadas.
   *
   * @param entities lista de entidades detectadas
   * @return mapa de entityType → cantidad de apariciones
   *
   * TODO (Ejercicio 5): Implementar este método.
   *
   *   Ejemplo:
   *     entities = List(
   *                  Person("Alan Turing"),
   *                  ProgrammingLanguage("Scala"),
   *                  Person("Ada Lovelace"),
   *                  University("MIT")
   *                )
   *     resultado = Map(
   *                   "Person"              -> 2,
   *                   "ProgrammingLanguage" -> 1,
   *                   "University"          -> 1
   *                 )
   */
  def countByType(entities: List[NamedEntity]): Map[String, Int] =
    entities
      .groupBy(entidad => entidad.entityType) // agrupo por entidad
      .view.mapValues(list => list.size)  // mapeo las lista de entidades a sus longitudes
      .toMap
  }
