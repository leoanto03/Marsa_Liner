
<style>
.ngdialog.ngdialog-theme-plain .ngdialog-content {
	max-width: 50%;
	width: 85%;
	position: absolute;
	top: 20%;
	left: 25%;
	margin: 0 auto;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body float-left padding-0">
			<div class="form-body form-horizontal">
				<div class="row m-t-sm">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<!--   <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label  vessel-text">From JV No.</label>
        <div class="col-md-7">
         <selectivity list="jvNoList" property="fromJvNo" id="fromJvNo"></selectivity>
        </div>
       </div>
       
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-3 col-lg-3">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label  vessel-text">To JV No.</label>
        <div class="col-md-7">
         <selectivity list="jvNoList" property="toJvNo" id="toJvNo"></selectivity>
        </div>
       </div>
      </fieldset>    
      
     </div>
     <div class="col-sm-12 col-md-6 col-lg-6">
      <div class="form-group">
       <button class="btn btn-primary" type="button" data-ng-click="jvBulkPrint();">
        Bulk Print
       </button>
      </div>
      
     </div> -->
						<div class="col-sm-12 col-md-2 col-lg-2">
							<fieldset>


								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">Year</label>

									<div class="col-md-7">
										<selectivity list="yearList" property="yearFilter"
											id="yearFilter1"></selectivity>
									</div>
								</div>
							</fieldset>

						</div>

						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>


								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">Status</label>

									<div class="col-md-7">
										<selectivity list="estimateTypeList" property="estFilter"
											id="estFilter1"></selectivity>
									</div>
								</div>
							</fieldset>

						</div>




						<div class="col-sm-12 col-md-3 col-lg-3">
							<div class="form-group">
								<button class="btn btn-success" type="button"
									data-ng-click="getList();">View</button>
								<button class="btn btn-info" type="button"
									data-ng-click="voyageClosing(rowCollection);">
									Consolidate</button>
							</div>

						</div>


					</div>

				</div>
			</div>
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
					<thead>
						<tr>

							<th class="width_1"><label class="i-checks m-b-none">
									<!-- <input type="checkbox" name="post[]"> <i></i> -->
							</label></th>
							<th class="sorting width_10" st-sort="year">Year</th>
							<th class="sorting width_10" st-sort="month">Month</th>
							<th class="sorting width_20" st-sort="week">Week</th>
							<th class="sorting width_12" st-sort="voyage">Voyage</th>
							<th class="sorting width_30" st-sort="vessel">Vessel</th>
							<th class="sorting width_30" st-sort="vessel">Service</th>
							<th class="sorting width_30" st-sort="vessel">Consolidate In</th>
							<!--  <th class="text-center">Action</th> -->
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="estimate in displayedCollection">
							<!-- <td class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></td> -->

							<td class="width_1 text-center"><label
								class="i-checks m-b-none"> <input type="checkbox"
									name="selectedTypes[]" ng-model="estimate.check"> <i></i>
							</label></td>

							<td class="sorting">{{estimate.year}}</td>
							<td class="sorting">{{estimate.month}}</td>
							<td class="sorting">{{estimate.week}}</td>
							<td class="sorting">{{estimate.voyage}}</td>
							<td class="sorting">{{estimate.vessel}}</td>
							<td class="sorting">{{estimate.service}}</td>
							<td class="sorting">{{estimate.consolidateVoyageName}}</td>


						</tr>
					</tbody>
				</table>

			</div>
			<div class="form-actions">
			<div class="row">
			<div class="col-md-12">
			<div class="form-group">
				<button class="btn btn-success" type="button"
					data-ng-click="getList();">Post to Incomplete Voyages</button>
				<button class="btn btn-danger type="button"
					data-ng-click="voyageClosing(rowCollection);">Close
					Voyages</button>
			</div>
			<%-- <footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer> --%>
		</div>
		</div>
		</div>
		</div>
		
		<!-- end widget content -->
	</div>
</div>


<script type="text/ng-template" id="voyageClosingPopup">

<div class="modal-header"> Consolidate Voyage </div>

 <div class="col-lg-12">
  <div class="col-lg-12">  


					
<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="form-group" style="
    padding-top: 22px;
">
								<label class="col-md-6 control-label" style="
    padding-left: 256px;
">Voyage Name </label>
								<div class="col-md-5">
										<input type="text" class="form-control input-sm"
										name="consolidateVoyage" id="consolidateVoyage"
										ng-model="consolidateVoyage" />

								</div>
							</div>

							 
						</fieldset>
					</div>


  </div>

</div>
<div class="modal-footer"style="
    padding-top: 79px;
    margin-right: 212px;
">
   <button class="btn btn-success"  type="button" id="save" ng-click="save();">
     Save
     </button>
 <button class="btn btn-danger" type="button" ng-click="closeDialog()" >Cancel</button>
</div>

 </script>