<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">

		<div class="panel panel-default">

			<div class="panel-body float-left padding-0">
				<div class="table-responsive ">
					<table class="table table-striped table-hover dataTable no-footer">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"></th>
								<!-- <th class="sorting" st-sort="dfID">ID</th> -->
								<th class="sorting" st-sort="quotation">DF Quote</th>
								<th class="sorting" st-sort="voyage">Voyage</th>
								<th class="sorting" st-sort="payername">Payer</th>
								<th class="sorting" st-sort="customername">Customer</th>
								<th class="sorting" st-sort="examount">Exchange Rate</th>
								<th class="sorting" st-sort="status">Status</th>

								<th class="text-center">Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objBean in displayedCollection">
								<td class=""><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]"> <i></i>
								</label> <!-- <td><span ng-if="objPuInvHdrLstBean.urIsView=='t'">
										<a ng-click="view(objPuInvHdrLstBean.lpoNo)"> <span
											tooltip="{{objPuInvHdrLstBean.lpoNo}}"
											class="tool-tip-span font-blue">{{objPuInvHdrLstBean.lpoNo}}</span>
									</a>
								</span> <span ng-if="objPuInvHdrLstBean.urIsView=='f'"> <span
										tooltip="{{objPuInvHdrLstBean.lpoNo}}" class="tool-tip-span">{{objPuInvHdrLstBean.lpoNo}}</span>
								</span></td> --> <!-- <td class="sorting ">{{objBean.dfID}}</td> -->
								<td><a ng-click="view(objBean.dfID)"> <span
										tooltip="{{objBean.dfID}}" class="tool-tip-span font-blue ng-scope ng-binding">{{objBean.quotation}}</span>
								</a></td>
								<td class="sorting ">{{objBean.voyage}}</td>
								<td class="sorting ">{{objBean.payername}}</td>
								<td class="sorting ">{{objBean.customername}}</td>
								<td class="sorting ">{{objBean.examount}}</td>
								<td class="sorting ">{{objBean.status}}</td>
								<td class=" td-actions text-center"><security:authorize
										access="hasRole('${form_code}_${modify}')">
										<span> <i class="fa  fa-pencil text-success text"
											ng-if="!objBean.status == 'Rejected' || objBean.status == 'Waiting'"
											data-ng-click="editRow(objBean.dfID,$index)"></i>
										</span>
									</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">

										<span> <i class="fa fa-trash-o text-danger-dker text"
											ng-if="!objBean.status == 'Rejected' || objBean.status == 'Waiting'"
											data-ng-click="deleteRow(objBean.dfID,$index)"></i>
										</span>
									</security:authorize> 
									<security:authorize access="hasRole('${form_code}_${approve}')">
									<span> <i class="fa fa-check"
										ng-if="!objBean.status == 'Rejected' || objBean.status == 'Waiting'"
										style="font-size: 20px; color: green"
										data-ng-click="appRove(objBean.dfID)"></i>
								</span> <span> <i class="fa fa-close"
										ng-if="!objBean.status == 'Rejected' || objBean.status == 'Waiting'"
										style="font-size: 20px; color: red"
										data-ng-click="reJect(objBean.dfID,$index)"></i>
								</span></security:authorize></td>

							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer panel-footer-list">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
	</div>
</div>

<script type="text/ng-template" id="approveDetails">

<div class="modal-header"> UPDATE REMARKS</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
                    <tr>
                     <th>Remarks</th>
                    </tr>		     	
            </thead>

                   <td><input class="col-md-5"  ng-model="excData.remarks" class="col-width-100" type="text"></td>
	        
		  
		   </table>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">
<button class="btn btn-success" type="button" ng-click="approvesave()">Approve</button>
 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>

<script type="text/ng-template" id="rejectDetails">

<div class="modal-header"> UPDATE REMARKS</div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
                    <tr>
                     <th>Remarks</th>
                    </tr>		     	
            </thead>

                   <td><input class="col-md-5"  ng-model="excData.remarks" class="col-width-100" type="text"></td>
	        
		  
		   </table>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">
<button class="btn btn-success" type="button" ng-click="rejectsave()">Reject</button>
 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>