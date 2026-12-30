
<!-- <div class="bg-light lter b-b wrapper-md">
 <div class="row">
  <div class="col-sm-12 col-xs-12 col-md-12">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Reports</a>
    </li>
    <li>
     <a x-ui-sref="#">CSR</a>
    </li>
    <li>
     <a x-ui-sref="#">AVERAGE WEIGHT PER TEU</a>
    </li>
   </ol>
  </div>
 </div>
</div> -->

<div class="wrapper-md">

 <div class="panel panel-default panel-default-form" st-table="displayedCollection" st-safe-src="avgWeightPerTeu" >
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-0">
				<li><a>Reports</a></li>
				<li><a x-ui-sref="app.reports.csr.avgWeigthPerTeu">AVERAGE WEIGHT PER TEU</a></li>
			</ol>
		</div>
  <section widget-grid id="widget-grid" style="padding-top: 15px;">
   <div class="row" align="center">
     <!--  <div class="col-md-6" align="right"> -->
	<div class="panel panel-default" style="width: 70%">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_20">POL - POD</th>
       <th class="width_20">AVG WT/TEU</th>
       <th class="width_20">POD - POL</th>
       <th class="width_20">AVG WT/TEU</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="pol in displayedCollection">
       <td class="width_20">
       <label ng-if="pol.polAvg != ''">
       {{pol.pol}} - {{pol.pod}}</label></td>
       <td class="width_20">{{pol.polAvg}}</td>
        <td class="width_20">
         <label ng-if="pol.podAvg != ''">
        {{pol.pod}} - {{pol.pol}}</label></td>
       <td class="width_20">{{pol.podAvg}}</td>
      </tr>
      
     </tbody>
    </table>
     <div id="exportDiv" style="display:none">
   </div>
   </div>
     <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
<!-- </div> -->
<%-- 	 <div class="col-md-6" align="left">
	<div class="panel panel-default" style="width:50%">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="width_20">POL - POD</th>
       <th class="width_20">AVG WT/TEU</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="pod in displayedCollection">
        <td class="width_20">
         <label ng-if="pod.podAvg != ''">
        {{pod.pod}} - {{pod.pol}}</label></td>
       <td class="width_20">{{pod.podAvg}}</td>
      </tr>
     </tbody>
    </table>
   </div>
     <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>

 </div> --%>
   </div>   
   
  </section>
    <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-primary" 
								ng-click="onAvgWeightPerTeu();">
								<i class="fa fa-save"></i> Export
							</button>
							</div>
  <!-- end widget content -->
 </div>
</div>
 </div>
</div>
