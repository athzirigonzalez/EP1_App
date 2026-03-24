class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val btnAceptar = findViewById<Button>(R.id.btnAceptar)

        btnAceptar.setOnClickListener {

            val nombre = etNombre.text.toString()

            val intent = Intent(this, SegundaActivity::class.java)
            intent.putExtra("nombre", nombre)

            startActivity(intent)
        }
    }
}