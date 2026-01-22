package com.maldonado.pablo.cazarpatos

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.maldonado.pablo.cazarpatos.database.RankingPlayerDBHelper

class RankingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ranking)

        OperacionesSqLite()
    }

    private fun OperacionesSqLite() {
        val db = RankingPlayerDBHelper(this)

        // Pruebas unitarias solicitadas en el laboratorio
        db.deleteAllRanking()
        db.insertRankingByQuery(Player("Jugador9", 10))
        db.readDucksHuntedByPlayer("Jugador9")
        db.updateRanking(Player("Jugador9", 5))
        db.deleteRanking("Jugador9")
        db.insertRanking(Player("Jugador9", 7))

        GrabarRankingSQLite()
        LeerRankingsSQLite()
    }

    private fun GrabarRankingSQLite() {
        val jugadores = arrayListOf(
            Player("Pablo.Maldonado", 11), // 👈 OBLIGATORIO
            Player("Jugador2", 6),
            Player("Jugador3", 3),
            Player("Jugador4", 9)
        )

        jugadores.sortByDescending { it.huntedDucks }

        for (jugador in jugadores) {
            RankingPlayerDBHelper(this).insertRanking(jugador)
        }
    }

    private fun LeerRankingsSQLite() {
        val jugadoresSQLite =
            RankingPlayerDBHelper(this).readAllRanking()

        val recyclerViewRanking: RecyclerView =
            findViewById(R.id.recyclerViewRanking)

        recyclerViewRanking.layoutManager =
            LinearLayoutManager(this)

        recyclerViewRanking.adapter =
            RankingAdapter(jugadoresSQLite)

        recyclerViewRanking.setHasFixedSize(true)
    }
}
