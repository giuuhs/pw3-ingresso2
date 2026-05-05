@RestController
@RequestMapping("/filmes")
public class FilmeController {

    @Autowired
    private FilmeService filmeService;
}

@GetMapping
public List<Filme> findAll() {
    return filmeService.findAll();
}