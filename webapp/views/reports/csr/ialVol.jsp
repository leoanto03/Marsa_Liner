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
     <a x-ui-sref="app.reports.csr">IAL VOL TREND(JV SECTORS)</a>
    </li>
   </ol> -->
  </div>
 </div>
</div>
</div>
<div class="wrapper-md">
 <div class="panel panel-default">
  <section widget-grid id="widget-grid" style="padding-top: 15px;">
   <div class="row" align="center">
      <div class="col-md-12">
	<div class="panel panel-default" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_20">Year</th>
       <th class="width_15">MARSALINER</th>
       <th class="width_15">XCL</th>
       <th class="width_15">TOTAL</th>
       <th class="width_15">MARSALINER SHARE</th>
       <th class="width_20">XCL SHARE</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="ssfBean in ialCollection">
       <td class="width_20">{{ssfBean.year}}</td>
       <td class="width_15">{{ssfBean.ssf}}</td>
       <td class="width_15">{{ssfBean.xcl}}</td>
       <td class="width_15">{{ssfBean.total}}</td>
       <td class="width_15">{{ssfBean.ssfGrowth}}</td>
       <td class="width_20">{{ssfBean.xclGrowth}}</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div></div>
<!--  <div class="col-md-6">
  <div class="panel panel-default" st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_20">Year</th>
       <th class="width_20">XCL</th>
       <th class="width_20">Growth</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="ssfBean in xclCollection">
       <td class="width_20">{{ssfBean.year}}</td>
       <td class="width_20">{{ssfBean.total}}</td>
       <td class="width_20">{{ssfBean.growth}}</td>
      </tr>
     </tbody>
    </table>
   </div>
  </div>
 </div> -->
      
    </div>
  </section>
 </div>
</div>