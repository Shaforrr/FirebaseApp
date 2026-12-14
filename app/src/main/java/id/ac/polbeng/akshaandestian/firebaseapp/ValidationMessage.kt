package id.ac.polbeng.akshaandestian.firebaseapp

import org.valiktor.ConstraintViolationException

object ValidationMessage {

    fun toIndonesian(
        exception: ConstraintViolationException
    ): String {

        return exception.constraintViolations.joinToString("\n") { violation ->

            val property = violation.property.toString()

            val message = when (property) {
                "empName" ->
                    "Nama harus memiliki 3 sampai 30 karakter"

                "empEmail" ->
                    "Format email tidak valid"

                "empAge" ->
                    "Umur harus berada antara 17 sampai 55 tahun"

                "empSalary" ->
                    "Pendapatan harus positif dan memiliki 6 sampai 10 digit"

                "empID" ->
                    "ID pegawai tidak valid"

                else ->
                    "Data yang dimasukkan tidak valid"
            }

            message
        }
    }
}
