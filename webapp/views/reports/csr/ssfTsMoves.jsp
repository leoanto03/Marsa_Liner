<script src="js/vendor/angular-chart/Chart.min1.js"></script>
<div class="bg-light lter b-b wrapper-md">
 <div class="row">
  <div class="col-sm-12 col-xs-12 col-md-12">
  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
   <!-- <ol class="breadcrumb padding-left-0">
    <li>
     <a>Reports</a>
    </li>
    <li>
     <a x-ui-sref="app.reports.csr">SSF T/S MOVES</a>
    </li>
   </ol> -->
  </div>
 </div>
</div>
</div>
<div class="wrapper-md">
  <div class="panel panel-default" >
  <section widget-grid id="widget-grid">
  <div class="row">
      <div class="col-md-3">
	<div class="panel panel-default" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_20">Year</th>
       <th class="width_20">Moves</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="ssfBean in ssfMoves">
       <td class="width_20">{{ssfBean.year}}</td>
       <td class="width_20">{{ssfBean.total}}</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>

 </div>
      <div class="col-md-9 " >
          <div class="font-bold" style="text-align: center;">MARSALINER T/S MOVES</div>
         <div class="b-a width_100">
           <canvas id="surveryInProgressBar2" height="100"></canvas>
           </div>
          </div>
    </div>
  </section>
   </div>
    </div>
