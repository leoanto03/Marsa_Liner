<div class="bg-light lter b-b wrapper-md">
 <div class="row">
  <div class="col-sm-12 col-xs-12 col-md-12">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Reports</a>
    </li>
    <li>
     <a x-ui-sref="app.reports.csr">MARSALINER VOL</a>
    </li>
   </ol>
  </div>
 </div>
</div>
<div class="wrapper-md">
 <div class="panel panel-default">
  <section widget-grid id="widget-grid">
   <div class="row">
      <div class="col-md-6">
        <div class="panel panel-default">
          <div class="panel-heading font-bold">VERESK T/S MOVES:2004-2014</div>
          <div class="panel-body">
            <div ui-jq="plot" ui-options="[
                { data: [[1,6.5],[2,6.5],[3,7],[4,8],[5,7.5],[6,7],[7,6.8],[8,7],[9,7.2],[10,7],[11,6.8],[12,7]], points: { show: true, radius: 6}, splines: { show: true, tension: 0.45, lineWidth: 5, fill: 0 } }
              ],
              {
                colors: ['#0d9488'],
                series: { shadowSize: 3 },
                xaxis:{
                  font: { color: '#ccc' },
                  position: 'bottom',
                  ticks: [
                    [ 1, 'Jan' ], [ 2, 'Feb' ], [ 3, 'Mar' ], [ 4, 'Apr' ], [ 5, 'May' ], [ 6, 'Jun' ], [ 7, 'Jul' ], [ 8, 'Aug' ], [ 9, 'Sep' ], [ 10, 'Oct' ], [ 11, 'Nov' ], [ 12, 'Dec' ]
                  ]
                },
                yaxis:{ font: { color: '#ccc' } },
                grid: { hoverable: true, clickable: true, borderWidth: 0, color: '#ccc' },
                tooltip: true,
                tooltipOpts: { content: '%x.1 is %y.4',  defaultTheme: false, shifts: { x: 0, y: 20 } }
              }" style="height: 240px; padding: 0px; position: relative;">


            </div>
          </div>
        </div>
      </div>
      <div class="col-md-6">
        <div class="panel panel-default">
          <div class="panel-heading font-bold">MARSALINER VOL TREND:2003-13</div>
          <div class="panel-body">
          <div ng-model="ssfvol"></div>
            <div ui-jq="plot" ui-options="[

                { data: {{ssfvol}}, label: 'Total Teus', bars: { show: true, barWidth: 0.6, fillColor: { colors: [{ opacity: 0.2 }, { opacity: 0.4}] } } }
              ],
              {
                colors: [ '#0d9488','#27c24c' ],
                series: { shadowSize: 2 },
                xaxis:{ font: { color: '#ccc' } },
                yaxis:{ font: { color: '#ccc' } },
                grid: { hoverable: true, clickable: true, borderWidth: 0, color: '#ccc' },
                tooltip: true,
                tooltipOpts: { content: '%s of %x is %y.4',  defaultTheme: false, shifts: { x: 0, y: 20 } }
              }" style="height: 240px; padding: 0px; position: relative;">


              </div>
          </div>
        </div>
      </div>


    </div>
  </section>
 </div>
</div>