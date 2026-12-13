package com.mzaini.kebunmini

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import kotlin.math.max

class MainActivity : Activity() {
    private val grid = Array(6) { IntArray(6) }
    private var coins = 120
    private lateinit var coinsView: TextView
    private lateinit var board: GridLayout
    private val icons = arrayOf("🌱", "🌿", "🌷", "🌻", "🍎")

    override fun onCreate(state: Bundle?) { super.onCreate(state); buildUi(); render() }

    private fun buildUi() {
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(24, 20, 24, 20); setBackgroundColor(Color.rgb(255,248,231)) }
        val title = TextView(this).apply { text = "🌿 Kebun Mini"; textSize = 28f; setTextColor(Color.rgb(46,125,50)); gravity = Gravity.CENTER; setPadding(0, 0, 0, 8) }
        coinsView = TextView(this).apply { textSize = 17f; gravity = Gravity.CENTER; setPadding(0,0,0,12) }
        val help = TextView(this).apply { text = "Tanam bibit, lalu gabungkan 3 tanaman sejenis!"; gravity = Gravity.CENTER; textSize = 15f; setPadding(0,0,0,14) }
        board = GridLayout(this).apply { columnCount = 6; rowCount = 6; alignmentMode = GridLayout.ALIGN_BOUNDS }
        root.addView(title); root.addView(coinsView); root.addView(help); root.addView(board, LinearLayout.LayoutParams(-1, 0, 1f))
        val plant = Button(this).apply { text = "🌱 Tanam bibit (10 koin)"; setOnClickListener { plantRandom() } }
        root.addView(plant, LinearLayout.LayoutParams(-1, 56))
        setContentView(root)
    }

    private fun render() {
        coinsView.text = "⭐ Bintang 0     🪙 $coins koin"
        board.removeAllViews()
        for (r in 0 until 6) for (c in 0 until 6) {
            val cell = TextView(this).apply { text = if (grid[r][c] == 0) "＋" else icons[grid[r][c] - 1]; textSize = 28f; gravity = Gravity.CENTER; setTextColor(Color.DKGRAY); setBackgroundColor(if ((r+c)%2==0) Color.rgb(220,242,205) else Color.rgb(204,235,190)); setOnClickListener { tap(r,c) } }
            val p = GridLayout.LayoutParams().apply { width=0; height=0; columnSpec=GridLayout.spec(c,1f); rowSpec=GridLayout.spec(r,1f); setMargins(3,3,3,3) }
            board.addView(cell,p)
        }
    }
    private fun tap(r:Int,c:Int) { if (grid[r][c] == 0 && coins >= 10) { grid[r][c]=1; coins-=10; render() } else if (grid[r][c] > 0) { coins += grid[r][c]*5; grid[r][c]=0; render() } }
    private fun plantRandom() { for (r in 0 until 6) for (c in 0 until 6) if (grid[r][c]==0 && coins>=10) { grid[r][c]=1; coins-=10; render(); return } }
}
