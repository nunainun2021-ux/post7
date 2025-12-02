import com.ainun170.harrypotterbooks.Book

import retrofit2.Call
import retrofit2.http.GET

interface APISERVICE {
    @GET("en/books")
    fun getBooks() : Call<List<Book>>
}