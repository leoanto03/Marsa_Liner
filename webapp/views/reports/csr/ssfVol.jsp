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
     <a x-ui-sref="app.reports.csr">SSF VOL</a>
    </li>
   </ol> -->
  </div>
 </div>
</div>
<div class="wrapper-md">
 <div class="panel panel-default">
  <section widget-grid id="widget-grid">
   <div class="row">
      <div class="col-md-6">
	<div class="panel panel-default" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_20">Year</th>
       <th class="width_20">Teus</th>
       <th class="width_20">Growth</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="ssfBean in displayedCollection">
       <td class="width_20">{{ssfBean.year}}</td>
       <td class="width_20">{{ssfBean.total  | number}}</td>
       <td class="width_20">{{ssfBean.growth}}</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>

  <div class="panel panel-default" st-table="displayedCurrentYears" st-safe-src="rowCurrentYears" style="width: 50%">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_20" ng-model="yearVal">{{yearVal}}</th>
       <th class="width_20">Teus</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body" style="text-align:center;">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="ssfIwsBean in displayedCurrentYears">
       <td class="width_20">{{ssfIwsBean.slotAc}}</td>
       <td class="width_20">{{ssfIwsBean.total | number}}</td>
      </tr>
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" >
       <td class="width_20">Total</td>
       <td class="width_20" ng-model="ssfIwstotal">{{ssfIwstotal | number}}</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>
 </div>
      
      <div class="col-md-6">
        <div class="panel panel-default">
          <div class="panel-heading font-bold" align="center">SSF VOL TREND {{fromYear}} - {{toYear}}</div>
          <div class="panel-body">
            <canvas id="surveryInProgressBar2" height="150"></canvas>
        </div>
      </div>

    </div>
  </section>
 </div>
</div>