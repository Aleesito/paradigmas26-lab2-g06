// =====================================================================
// Ejercicio 6: Integración del sistema completo
// =====================================================================

object Main {
  def main(args: Array[String]): Unit = {

    // ------------------------------------------------------------------
    // Paso 1: Cargar diccionarios
    // ------------------------------------------------------------------
    // TODO (Ejercicio 2)
    println("\n====== Reddit post NER Object Oriented ======\n")

    val dictionary: List[NamedEntity] = Dictionary.loadAll()    
    println(s"Diccionario cargado: ${dictionary.size} entidades.\n")

    // ------------------------------------------------------------------
    // Paso 2: Descargar posts
    // ------------------------------------------------------------------
    val subscriptions = FileIO.readSubscriptions()

    val allPosts: List[(String, List[String])] = subscriptions.map { url =>
      println(s"| Descargando posts de: $url")
      val json   = FileIO.downloadFeed(url)
      val titles = FileIO.extractPostTitles(json)
      (url, titles)
    }

    // ------------------------------------------------------------------
    // Paso 3: Detectar entidades y mostrar resultados por post
    // ------------------------------------------------------------------
    // TODO (Ejercicios 3, 4 y 6):
    //   Para cada post:
    //     1. Detectar entidades
    //     2. Formatear y mostrar el resultado
    val entities: List[NamedEntity] = allPosts.flatMap {case (_, titles) =>
      titles.flatMap { title =>
        val detectedEntities = Analyzer.detectEntities(title, dictionary)
        println(Formatters.formatNERResult(title, detectedEntities))  // imprimo con formato
        detectedEntities
      }
    }

    // ------------------------------------------------------------------
    // Paso 4: Estadísticas globales
    // ------------------------------------------------------------------
    // TODO (Ejercicios 5 y 6):
    //   1. Recolectar TODAS las entidades detectadas en todos los posts
    //   2. Contar por tipo
    //   3. Mostrar el resumen

    // entities ya tiene todas las entidades detectadas de todos los posts
    val statsMap : Map[String, Int] = Analyzer.countByType(entities)
    println(Formatters.formatEntityStats(statsMap, entities))

  }
}
