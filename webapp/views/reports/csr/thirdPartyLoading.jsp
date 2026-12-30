<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <!-- <div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold"> -->   
   <%@include file="/views/layout/panel-header.jsp"%>
  <!-- </div> -->
  <section widget-grid id="widget-grid" style="padding-top: 15px;">
   <div class="row" align="center">
      <div class="col-md-12">
	<div class="panel panel-default" style="width: 70%">
   <div class="table-responsive ">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="width_30">POL - POD</th>
       <th class="width_20">{{prevYear}}(TEUS)</th>
       <th class="width_20">{{currentYear}}(TEUS)</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="tpl in displayedCollection">
      <td class="width_20">{{tpl.pol}} - {{tpl.pod}}</td>
       <td class="width_20">{{tpl.prevYearValue}}</td>
         <td class="width_20">{{tpl.lastYearValue}}</td>
      </tr>
     </tbody>
    </table>
    <div id="exportDiv" style="display:none">
   </div>
     <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
  </div>
</div>
 </div>
  </section>
  <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-primary" 
								ng-click="onThirdPartyExp();">
								<i class="fa fa-save"></i> Export
							</button>
							</div>
  <!-- end widget content -->
 </div>
</div>