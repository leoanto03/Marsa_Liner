<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
	<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="serviceList">
		 <%@include file="/views/layout/panel-header.jsp"%> 

		<div class="panel-body float-left padding-0">

			<!-- Table for Agent Directory -->
			<div class="table-responsive">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
						<th class="sorting width_5 text-center" st-sort="slno">Sl No</th>
							<th class="sorting width_5" st-sort="service">Service</th>
							<th class="sorting width_15" st-sort="frequency">Frequency
								Name</th>
							<th class="sorting width_5" st-sort="ServiceorJV">Service or
								JV</th>
							<th class="sorting width_5" st-sort="VesselOperator">Vessel
								Operator</th>
							<th class="sorting width_5" st-sort="NoofVessels">No. of
								Vessels</th>
							<th class="sorting width_5" st-sort="Vessels">Vessels</th>
							<th class="sorting width_5" st-sort="Nominal">Nominal
								Capacity</th>
							<th class="sorting width_5" st-sort="EffectiveCapacity">Effective
								Capacity @ 14 tons (TEU)</th>
							<th class="sorting width_5" st-sort="PortRotation">Port
								Rotation</th>
							<th class="text-center width_5">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0 ? 'even' : 'odd'" ng-repeat="agentItem in displayedCollection">
						   <td class="text-center">{{ agentItem.slno }}</td>
							<td>{{ agentItem.service }}</td>
							<td>{{ agentItem.frequency }}</td>
							<td>{{ agentItem.gfsOwnOrJv }}</td>
							<td>{{ agentItem.vesselOperator }}</td>
							<td>{{ agentItem.noOfVessels }}</td>
							<td>{{ agentItem.vessels }}</td>
							<td>{{ agentItem.nominalCapacity }}</td>
							<td>{{ agentItem.effectiveCapacityTeu }}</td>
							<td>{{ agentItem.portRotation }}</td>
							<td class="td-actions text-center">
							<span>
							<i class="fa fa-pencil text-success text" data-ng-click="editRow(agentItem, $index)">
							</i></span></td>
						</tr>
					</tbody>
				</table>
				

			<!-- 	<a id="tbbulkExportNew" stype="display:none"
					href="filePath/AGENTS_MATRIX.xlsx" download="AGENTS_MATRIX.xlsx"></a> -->
			</div>
	
			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>
<script type="text/ng-template" id="fileModal">
    <div class="modal-header">File Upload</div>
    <div class="row">
        <div class="col-lg-12">
            <div class="col-lg-12">
                <input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadFile(this)" accept=".xls,.xlsx,.xlsm" />
            </div>
        </div>
    </div>
    <div class="modal-footer">
 <a href="assets/docs/GFS_Service_Profile_Sample.xlsx" class="control-label">Download sample excel file <b style="color: red;font-size: 13px;">New!</b></a>      
  <button class="btn btn-info" type="button" ng-click="uploadServiceProfileExcel('U')">Upload</button>
       
        <button class="btn btn-danger" ng-click="closeFileDialog()">Cancel</button>
    </div>
</script>

<script type="text/javascript">
	$(document).ready(function() {
		$('[data-toggle="popover"]').popover();
	});
</script>





