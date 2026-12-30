<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
			<div class="form-body form-horizontal">
				<div class="row m-t-sm">
					<div class="col-sm-12 col-md-12 col-lg-11 ">
						<button class="btn btn-primary pull-right" type="button"
							data-ng-click="insuranceList();" style="margin-left: 51px;">Insurance List</button>
						<button class="btn btn-primary pull-right" type="button"
							data-ng-click="redelivered();">Redelivered List</button>
					</div>
				</div>
			</div>
			<div class="table-responsive ">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </th>
       <th class="sorting width_20" st-sort="vesselName">Vessel Name</th>
       <th class="sorting width_20" st-sort="redelivered">Re-Delivered</th>
       <th class="sorting width_15" st-sort="status">Status</th>
       <th class="sorting width_15" >Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objVesselApproval in displayedCollection">
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td> <a ng-click="view(objVesselApproval.vesselApprovalId)">
		             <span tooltip="{{objVesselApproval.vesselName}}" class="tool-tip-span font-blue">{{objVesselApproval.vesselName}}</span>
		         </a>
       </td>
       <td class="">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]" ng-click="updateRedelivery(objVesselApproval)" ng-model="objVesselApproval.redelivered" >
         <i></i>
        </label>
       </td>
       <td>{{objVesselApproval.statusName}}</td>
       <td class="td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="vesselApprovalEdit(objVesselApproval.vesselApprovalId)"></i>
         </span>
        </security:authorize>
       
        <!-- <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="vesselApprovalEdit(objVesselApproval.vesselApprovalId)"></i>
        </span> -->
       </td>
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
        <ng-bs3-datepicker data-ng-model="tmpPop.redeliveredDate" name="redeliveredDate" friendly-name="redeliveredDate" validation="required" />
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