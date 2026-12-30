<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="breadcrumb-wrapper ng-scope">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		
		<%@include file="/views/layout/panel-header.jsp"%>
		

		
	
<style>

.table>thead>tr>th {
	padding: 8px 15px 8px 15px;
	background: #0c4f88 !important;
	color: #fff;
}

.tableFixHead {
	overflow: auto;
	height: 100%;
	width: 100%;
}


</style>


<div class="panel panel-default panel-default-form ">
				<div class="panel-body">
					<form name="allocationForm" method="post" class="form-horizontal"
						novalidate>
							
						
						<div class="row pl2pc pr10pc">



							<div class="col-md-4">
								<div class="form-group">
									<label class="col-md-5 control-label">Created From</label>
									<div class="col-md-6">
										<ng-bs3-datepicker
									    data-ng-model="salesSupport.fromDate" 
										id="fromDate" name="fromDate"
										friendly-name="fromDate" />
									</div>
								</div>
							</div>
							 
							
							<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Created To </label>
								<div class="col-md-6">
						            <ng-bs3-datepicker
									    data-ng-model="salesSupport.toDate" 
										id="toDate" name="toDate"
										friendly-name="toDate" />
										
								</div>
							</div>
							</div>
							
							
							
							
							<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Customer </label>
								<div class="col-md-6">
								<input type="text" class="form-control input-sm"
									 data-ng-model="salesSupport.customer"
										name="customer" friendly-name="customer" />
								</div>
							</div>
						</div>
						
						
						
						
						<div class="col-md-4">
						<div class="form-group">
								<label class="col-md-5 control-label">Visit Date From</label>
								<div class="col-md-6">
									<ng-bs3-datepicker
									    data-ng-model="salesSupport.visitdtFrom" 
										id="visitdtFrom" name="visitdtFrom"
										friendly-name="visitdtFrom" />
								</div>
							</div>
							</div>
							
							
							<div class="col-md-4">
						<div class="form-group">
								<label class="col-md-5 control-label">Visit Date To</label>
								<div class="col-md-6">
									<ng-bs3-datepicker
									    data-ng-model="salesSupport.visitdtTo" 
										id="visitdtTo" name="visitdtTo"
										friendly-name="visitdtTo" />
								</div>
							</div>
							</div>
							
							<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Created By </label>
								<div class="col-md-6">
								<input type="text" class="form-control input-sm"
									 data-ng-model="salesSupport.createdBy"
										name="createdBy" friendly-name="createdBy" />
								</div>
							</div>
						</div>
							
							
							<br><br><br><br><br><br><br><br><br><br>
							</div> 
					<div class="col-md-12 text-center">
								<div class="col-md-12 " style=" margin-top: -66px;">
									<button class="btn btn-success" type="button"
										ng-click="search()">
										<i class="fa fa-search"></i> Search
									</button>
									<button class="btn btn-info" type="button"
										data-ng-click="reset()">
										<i class="fa fa-undo"></i> Reset
									</button>

                               <button class="btn btn-info" type="button"
								ng-click="excelExport()" style="background: brown;">
								<i class="fa fa-file-excel-o"></i> Export Excel
			                   </button>
			
			                     <a id="containerIdle" stype="display:none"
					                href="filePath/SALES_UPDATE_ENTRY.xlsx" download="SALES_UPDATE_ENTRY.xlsx"></a> 
				
								
								 
								</div>
						</div>
					</form>
				</div>
				
			<div class="panel-body " style="width: 100%;">
				<div class="table-responsive" style="border: 1px solid #CCC;">
<table class="table table-striped table-hover dataTable no-footer"style="width: 100%">
<thead class="dataTables-Main-Head"style="background-color: #e2e2e2;">					
	<tr>
	
								 <th colspan="1" rowspan="1" class="text-left width_1">CREATED DATE</th>
								 <th colspan="1" rowspan="1" class="text-left width_1">CALL DATE</th>
								 <th colspan="1" rowspan="1" class="text-left width_5">CUSTOMER</th>
								  <th colspan="1" rowspan="1" class="text-left width_3">TERRITORY </th>
								 <th colspan="1" rowspan="1" class="text-left width_1">FOLLOW UP DATE</th>
								 <th colspan="1" rowspan="1" class="text-left width_1 ">IS VISIT REQ</th>
								 <th colspan="1" rowspan="1" class="text-left width_1">VISIT DATE</th>
								 <th colspan="1" rowspan="1" class="text-left width_1">CREATED BY</th> 
							     <th colspan="1" rowspan="1" class="text-center width_1">ACTION</th> 
								
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="items in displayedCollection" data-ng-click="" >							
				    		
							<td ng-show="true">{{items.createdDate}}</td>
							<td ng-show="true">{{items.callDate}}</td>
							<td ng-show="true">{{items.customer}}</td>
							<td ng-show="true">{{items.terrCode}}</td>
							<td ng-show="true">{{items.followUpDate}}</td>
							<td ng-show="true"> <label class="i-checks checkbox-inline"> <input
										type="checkbox" name="visitReqd" ng-model="items.visitReqd" >   <i></i></label></td>
							<td ng-show="true">{{items.tentVstDate}}</td>
							<td ng-show="true">{{items.createdBy}}</td>
						    <td class=" td-actions text-center"> 							
							 <span>
                             <i class="fa  fa-pencil text-success text" data-toggle="tooltip" title="Edit"
                                       data-ng-click="editRow(items.salesSupportId)"></i>
                             </span>    
                              <span>
                                   <i class="fa fa-trash-o text-danger-dker text"  data-toggle="tooltip" title="Delete"
                                        data-ng-click="delete(items.salesSupportId)"></i>
                                </span>
                                
                               <span><i class="fa fa-eye" data-toggle="tooltip" title="View "
										data-ng-click="view(items.salesSupportId)"></i> </span>
								
        
                           </td>		
		
						</tr>
					</tbody>
				</table>
			 </div> 
			<footer class="panel-footer panel-footer-list" style="padding:0px;">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
			</div></div>
		
	</div>
</div>