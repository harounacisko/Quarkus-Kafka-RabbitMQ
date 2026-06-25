import React, { useState } from 'react'
import { useEffect } from 'react';
import { getTopTen } from '../service/TopTenService';
import { BarChart, PieChart } from '@mui/x-charts';

const pad = {
  padding: "10px",
  textAlign: "center"
}


const divDisplay = {
  display: "flex",
}

const Home = () => {
  let [barData, setBarData] = useState([]);
  let [pieData, setPieData] = useState([]);

  useEffect(
    () => {
      handleGetTopTen()
    }, []
  )

  let handleGetTopTen = () => {

    getTopTen().then(resp => {
      setBarData(resp.data)
      setPieData(resp.data.map((item, index) => (
        {
          id: index,
          value: item.amount,
          label: item.name
        }
      )))
    })
      .catch(err => console.log("error"))
  }



  return (
    <div style={divDisplay}>
      <BarChart
        xAxis={[
          {
            id: 'barCategories',
            data: barData.map(item => item.name),
            height: 28,
          },
        ]}
        series={[{ data: barData.map(item => item.amount), },]}
        height={300}
      />

      <PieChart series={[{ data: pieData, },]} width={200} height={400} />

    </div>
  )
    ;
}

export default Home