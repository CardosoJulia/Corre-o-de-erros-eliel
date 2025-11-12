@RestController @RequestMapping(path = "/books") public class BookController {

@Autowired
private BookService bookService;

@GetMapping
public ResponseEntity<List<BookModel>> listarLivros(){
    //Verifica se a lista de livros está vazia
    List<BookModel> list = bookService.findAll();
     if (list.isEmpty()) {
            return ResponseEntity.noContent().build(); 
        }

        return ResponseEntity.ok(list); 
    }

@PostMapping
public ResponseEntity<BookModel> criarLivro(@Valid @RequestBody BookModel bookModel){
    // verificar se o bookModel é válido ou se o ID está correto
    BookModel novoLivro = bookService.criarLivro(bookModel);
    URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
          
    .buildAndExpand(novoLivro.getId()).toUri();
    
    BookModel response = bookService.criarLivro(bookModel); 
   return ResponseEntity.created(uri).body(novoLivro);  // Erro: Falta tratar falhas de criação
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> deletarLivro(@PathVariable Long id){
    // verificar se o livro existe antes de excluir
    bookService.deletarLivro(id); 
  if (bookOptional.isEmpty()) {
            return ResponseEntity.notFound().build(); 
        }

        bookService.deletarLivro(id);
        return ResponseEntity.noContent().build(); 
    }

@PutMapping("/{id}")
public ResponseEntity<BookModel> update(@PathVariable Long id, @Valid @RequestBody BookModel bookModel){
    //  verificar se o livro existe antes de tentar atualizar
    BookModel livroAtualizado  = bookService.update(id, bookModel); 
    if (livroAtualizado == null) {                       // Erro: Falta tratar o caso onde o livro não é encontrado

            return ResponseEntity.notFound().build(); 
        }

        return ResponseEntity.ok().body(livroAtualizado);
    }

}