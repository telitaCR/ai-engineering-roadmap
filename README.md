# Ruta Práctica: Ingeniería de IA (4 Semanas)

Plan de aprendizaje práctico organizado en **2 bloques diarios de 40 minutos**:
- **Bloque A (Constructor):** Implementación de código, SDKs, RAG, Tool Calling y Evals.
- **Bloque B (Asistente & Tokens):** Configuración de asistentes (`AGENTS.md` / `CLAUDE.md`), prompts C-T-R-F y optimización de costos.

## Progreso General
- [x] **Semana 1:** Entorno Configurable, APIs y Salidas Estructuradas (0/10)
- [ ] **Semana 2:** Embeddings y RAG (0/10)
- [ ] **Semana 3:** Tool Calling, Agentes y Claude (0/10)
- [ ] **Semana 4:** Evaluación (Evals), Seguridad y Costos (0/10)

---

## Semana 1: Entorno Configurable, APIs y Salidas Estructuradas
- [ ] **Día 1 - Bloque A:** Configurar proyecto local y primera llamada por SDK registrando tokens de entrada/salida (Gemini / Claude Haiku).
- [ ] **Día 1 - Bloque B:** Instalar asistente configurable (Antigravity, OpenCode o Cline) y crear `.aiignore`.
- [ ] **Día 2 - Bloque A:** Experimentar con `temperature` (`0.0` vs `0.8`) y `system instructions`.
- [ ] **Día 2 - Bloque B:** Crear `AGENTS.md` y `CLAUDE.md` (<15 líneas) con reglas de arquitectura.
- [ ] **Día 3 - Bloque A:** Implementar *Structured Outputs* (JSON Schema / clases tipadas).
- [ ] **Día 3 - Bloque B:** Practicar fórmula C-T-R-F (`@Archivo`) y limpieza de contexto con `/clear`.
- [ ] **Día 4 - Bloque A:** Implementar *streaming* y reintentos ante *rate limits*.
- [ ] **Día 4 - Bloque B:** Practicar depuración quirúrgica pasando solo las últimas 10 líneas del *stack trace*.
- [ ] **Día 5 - Bloque A:** **Mini-proyecto 1 (Parte 1):** Parser y esquema JSON para extractor de correos/facturas.
- [ ] **Día 5 - Bloque B:** **Mini-proyecto 1 (Parte 2):** Aplicar flujo *Planificar -> Ejecutar* para completar el endpoint.

## Semana 2: Embeddings y RAG
- [ ] **Día 1 - Bloque A:** Generar *embeddings* de 5 frases y calcular similitud del coseno.
- [ ] **Día 1 - Bloque B:** Generar tests unitarios con asistente económico pasando solo la firma del método.
- [ ] **Día 2 - Bloque A:** Implementar *chunking* con solapamiento (*overlap*) sobre un manual técnico.
- [ ] **Día 2 - Bloque B:** Medir tokens por *chunk* y ajustar tamaño para equilibrar precisión y costo.
- [ ] **Día 3 - Bloque A:** Levantar base vectorial local (`pgvector` en Docker o Chroma) y guardar vectores + metadatos.
- [ ] **Día 3 - Bloque B:** Generar `docker-compose.yml` y scripts SQL usando C-T-R-F.
- [ ] **Día 4 - Bloque A:** Conectar recuperación (Top-3 fragmentos) + generación de respuesta.
- [ ] **Día 4 - Bloque B:** Comparar fidelidad al contexto entre **Claude Haiku** y otro modelo económico.
- [ ] **Día 5 - Bloque A:** **Mini-proyecto 2 (Parte 1):** Ingesta y búsqueda semántica sobre documentación real.
- [ ] **Día 5 - Bloque B:** **Mini-proyecto 2 (Parte 2):** Añadir citas exactas de sección y control de tokens por consulta.

## Semana 3: Tool Calling, Agentes y Claude
- [ ] **Día 1 - Bloque A:** Definir primera función local (*Function Calling*) con descripción corta.
- [ ] **Día 1 - Bloque B:** Probar **Claude** (Haiku/Sonnet) en flujo de múltiples pasos y selección de herramientas.
- [ ] **Día 2 - Bloque A:** Programar bucle completo de ejecución (*tool call -> ejecución -> retorno -> respuesta*).
- [ ] **Día 2 - Bloque B:** Configurar ejecución automática de tests tras ediciones en el entorno.
- [ ] **Día 3 - Bloque A:** Añadir 2 herramientas más con validación estricta de parámetros.
- [ ] **Día 3 - Bloque B:** Diseñar arquitectura con **Claude Sonnet** e implementar código con modelo económico.
- [ ] **Día 4 - Bloque A:** Implementar historial por sesión con ventana deslizante (últimos 6 mensajes).
- [ ] **Día 4 - Bloque B:** Auditar conteo acumulado de tokens tras 10 turnos de conversación.
- [ ] **Día 5 - Bloque A:** **Mini-proyecto 3 (Parte 1):** Backend de agente de soporte con consulta a BD.
- [ ] **Día 5 - Bloque B:** **Mini-proyecto 3 (Parte 2):** Añadir confirmación explícita antes de acciones de escritura.

## Semana 4: Evaluación (Evals), Seguridad y Costos
- [ ] **Día 1 - Bloque A:** Crear dataset de 15 casos de prueba (entrada + salida esperada).
- [ ] **Día 1 - Bloque B:** Generar 10 *edge cases* difíciles usando **Claude** en un solo prompt estructurado.
- [ ] **Día 2 - Bloque A:** Implementar script *LLM-as-a-Judge* con **Claude** para calificar fidelidad (1-5).
- [ ] **Día 2 - Bloque B:** Optimizar prompt del juez para devolver JSON mínimo (`score` + `reason` <= 15 palabras).
- [ ] **Día 3 - Bloque A:** Probar ataques básicos de *Prompt Injection* y añadir validaciones.
- [ ] **Día 3 - Bloque B:** Hacer *red-teaming* controlado contra el *system prompt* y blindarlo.
- [ ] **Día 4 - Bloque A:** Correr benchmark de 15 casos comparando **Claude Haiku**, **Gemini Flash** y un modelo grande.
- [ ] **Día 4 - Bloque B:** Documentar matriz de decisión calidad/precio por tipo de tarea.
- [ ] **Día 5 - Bloque A:** Revisar secretos (`.env`), logs y tests pasando al 100%.
- [ ] **Día 5 - Bloque B:** Generar `README.md` arquitectónico de cada mini-proyecto usando referencias `@`.
