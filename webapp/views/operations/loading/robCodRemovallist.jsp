<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection"
  st-safe-src="rowCollection">
   <%@include file="/views/layout/panel-header.jsp"%> 
  <div class="table-responsive">
  <form class="form-horizontal" name="cashflowLedgerForm" novalidate
				method="POST">
 <!--  <div class="panel-body float-left padding-0"> -->
  <!--  <div class="table-responsive "> -->
  
<!--   <table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info">
					 -->
    <table id="dt_basic" class="table table-striped table-hover dataTable no-footer" width="100%" 
   aria-describedby="dt_basic_info" >
     <thead class="dataTables-Main-Head">
     <thead>
      <tr>
      <th class="width_1"></th>
        <th class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]"
        ng-model="objDistanceItem.checkAll"> <i></i>
       </label></th> 
       <th class="width_10" st-sort="robCode">Rob Code</th> 
       <!-- <th class="sorting width_10" st-sort="customer">Vessel</th>  -->
       <th class="width_10" st-sort="units">No Of units(20)</th>
       <th class="width_10" st-sort="units">No Of units(40)</th>
     <th class="width_10" st-sort="container">Container</th> 
       <!-- <th class="sorting width_10" st-sort="trade"> ROB Reason </th> -->
       <!-- <th class="sorting width_10" st-sort="trade"> ROB Reason </th> -->
       <!-- <th class="sorting width_10" st-sort="robgiInvoiceNo">Charge</th> -->
       <th class="width_20" st-sort="trade"> ROB Reason </th>
        <th class="width_30" st-sort="trade">Remarks <span style="color: red;">*</span></th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objDistanceItem in displayedCollection">
     <td></td>
      <td class="width_1"><label class="i-checks m-b-none"> <input type="checkbox" name="post[]" 
      ng-model="objDistanceItem.check"   ng-change = check(objDistanceItem.check) >  <i></i>
       </label></td> 
       <td>{{objDistanceItem.robCode}}</td>
        <!-- <td>{{objDistanceItem.vessel}}</td> -->
       <td>{{objDistanceItem.unit20}}</td>
       <td>{{objDistanceItem.unit40}}</td>
     <td class="width_5" >{{objDistanceItem.container}}</td>  
       <!-- <td>{{objDistanceItem.trade}}</td>  -->
       <!-- <td>{{objDistanceItem.trade}}</td>  -->
       <!-- <td>{{objDistanceItem.robgiInvoiceNo}}</td>  -->
       <td>{{objDistanceItem.trade}}</td> 
       <!-- <td>{{objDistanceItem.trade}}</td>  -->
       		<td><!-- <div class="col-md-5 inputGroupContainer">
								<input type="text"
								data-ng-model="invoiceViewHeader.containerNo"
									class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
							</div>	 -->
							<input type="text" class="form-control input-sm"
										name="Remarks" ng-model="objDistanceItem.remarks"
										validation="required" friendly-name="Remarks" /></td>			      	       	           
      </tr>
     </tbody>
    </table>
    <div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success"
								ng-click="save(displayedCollection)">
								<i class="fa fa-save"></i> Save
							</button>
						</div>
					</div>
	</div>
 <!--   </div> -->
      <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
<!--   </div> -->
  </form>
  <!-- end widget content -->
 </div>
</div>