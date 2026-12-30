<div class="wrapper-md">
	<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
		<input type="hidden" value="F0199" id="form_code_id"> <input type="text" st-search=""
			class="form-control  input-sm p-tb-10 bg-white rounded padder" placeholder="Search"
			style="width: 226px; float: right;"> <br></br>
			<div class="panel-body">
				<div class="table-responsive ">

					<table class="table table-striped table-hover dataTable no-footer">

						<thead class="dataTables-Main-Head">
							<tr>
								<th class="sorting width_15 text-center" st-sort="companyName">Voyage</th>
								<th class="sorting width_30 text-center" st-sort="supplierName">Approve Status</th>
								<th class="sorting width_30 text-center" st-sort="mapPortCode">Approve Date</th>
								<th class="sorting width_10 text-center" st-sort="status">Approved By</th>
								<th class="text-center width_18">Action</th>
							</tr>
						</thead>

						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0 ? 'even' : 'odd'"
								ng-repeat="row in displayedCollection">
								<td class="sorting width_20 text-center">{{row.voyage}}</td>
								<td class="sorting width_30 text-center">{{row.approveStatus}}</td>
								<td class="sorting width_30 text-center">{{row.approveDate}}</td>
								<td class="width_10 text-center">{{row.rvcVoyageApproveBy}}</td>
								<td class=" td-actions text-center width_18">
									<span>
										<i class="fa fa-info-circle text-primary ng-scope" style="curson: pointer; color: red;"
											data-toggle="tooltip" data-original-title="Info" data-ng-click="viewDetails(row)"></i>
									</span>
								</td>
							</tr>
						</tbody>
					</table>

				</div>
				<footer class="panel-footer panel-footer-list">
					<%@include file="/views/layout/panel-footer-pagination-custom.jsp" %>
				</footer>
				<div class="text-center" style="margin-top: 5px;">
					<button class="btn btn-danger" ng-click="cancel()">Cancel</button>
				</div>
			</div>
	</div>
</div>
<script type="text/ng-template" id="voyageRvcCloseDetails">
  <div class="wrapper-md">
    <div class="panel-body padding-0">
      <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
          <table class="table table-striped table-hover dataTable no-footer">
            <thead class="dataTables-Main-Head">
              <tr>
                <legend class="text-center" colspan="6">Details Info</legend>
              </tr>
            </thead>
            <tbody class="dataTables-Main-Body">
				<tr>
				 	 <td align="center"><b>Voyage</b></td>
				  	<td align="center">{{details.voyage}}</td>
				 </tr>
				 <tr>
					 <td align="center"><b>Port Rotation</b></td>
				 	<td align="center">{{details.portRotation}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>Review HOD</b></td>
				 	<td align="center">{{details.reviewHod}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>Command HOD</b></td>
				 	<td align="center">{{details.commandHod}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>HOD Status</b></td>
				 	<td align="center">{{details.hodStatus}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>Review Capt</b></td>
				 	<td align="center">{{details.reviewCapt}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>Command Capt</b></td>
				 	<td align="center">{{details.commandCapt}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>Capt Status</b></td>
				 	<td align="center">{{details.captStatus}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>Created By</b></td>
				 	<td align="center">{{details.createdBy}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>Created Date</b></td>
				 	<td align="center">{{details.createdDate}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>Approve Status</b></td>
				 	<td align="center">{{details.approveStatus}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>Approve By</b></td>
				 	<td align="center">{{details.rvcVoyageApproveBy}}</td>
				</tr>
				 <tr>
					 <td align="center"><b>Approve Date</b></td>
				 	<td align="center">{{details.approveDate}}</td>
				</tr>
            </tbody>
          </table>
        </div>
        <div class="col-sm-12 col-md-12 col-lg-12">
          <div class="form-actions m-b-none">
            <button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</script>