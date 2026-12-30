<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollectionRdlvrd">
		<%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
		<div class="col-sm-12 col-md-12 col-lg-12 ">
		<div class="col-sm-6 col-md-6 col-lg-6 ">
	 <div class="panel-heading panel-heading-form font-bold" style="border:0px solid blue;background-color: #42a5f5;" >
   <ol class="breadcrumb inline-block padding-left-10" >
    <li>
      <a>Commercial</a>
    </li>
    <li>
     <a>Chartering</a>
    </li>
    <li>
     <a x-ui-sref="app.operations.charterhirestatement.list">Charter Hire Statement</a>
    </li>
    <li>
     <a x-ui-sref="app.commercial.charterStmtRedelivery.list">Redelivery List</a>
    </li>
   </ol>
  </div>  
  </div>
  <div class="col-sm-6 col-md-6 col-lg-6 ">
  	<input type="hidden" value="F0130" id="form_code_id"> <input
			type="text" st-search=""
			class="form-control  input-sm p-tb-10 bg-white rounded padder"
			placeholder="Search" style="width: 226px; float: right;"> <br></br>
	</div>	
	</div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_20" st-sort="vesselName">Vessel
								Name</th>
							<th class="sorting width_20" st-sort="redelivered">Re-Delivered</th>
							<th class="sorting width_15" st-sort="status">Status</th>
							<th class="sorting width_15">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objVesselApproval in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td><a ng-click="view(objVesselApproval.vesselApprovalId)">
									<span tooltip="{{objVesselApproval.vesselName}}"
									class="tool-tip-span font-blue">{{objVesselApproval.vesselName}}</span>
							</a></td>
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"
									ng-click="updateRedelivery(objVesselApproval)"
									ng-model="objVesselApproval.redelivered"> <i></i>
							</label></td>
							<td>{{objVesselApproval.statusName}}</td>
							<td class="td-actions text-center">
									<span> <i class="fa  fa-pencil text-success text"
										data-ng-click="vesselApprovalEdit(objVesselApproval.vesselApprovalId)"></i>
									</span> <!-- <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="vesselApprovalEdit(objVesselApproval.vesselApprovalId)"></i>
        </span> --></td>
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
<script type="text/ng-template" id="charterRedelivery">
<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-heading font-bold">Confirmation</div>
  <div class="panel-body">
   <div>Are you sure to switch vessel status?</div>
	<div class="form-group">
       <label class="col-md-4 control-label">
        Redeliver Date
       </label>
       <div class="col-md-5">
        <ng-bs3-datepicker data-ng-model="tmpPop.returnBackDate" name="returnBackDate" friendly-name="returnBackDate" validation="required" />
       </div>
      </div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button class="btn btn-success" type="submit" ng-click="confirm()">
       <i class="fa fa-check"></i>
       Yes
      </button>
      <button ng-model="add" class="btn btn-danger" type="button"  ng-click="cancelRedelivery()">
       <i class="fa fa-close"></i>
       No
      </button>
     </div>
    </div>
   </div>
  </div>
 </div>
</div>
</script>