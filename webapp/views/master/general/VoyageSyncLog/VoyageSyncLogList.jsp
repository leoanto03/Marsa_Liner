<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<div class="panel-heading panel-heading-form font-bold" style="display: flex; align-items: center; justify-content: space-between; padding: 8px 15px; min-height: 40px;">
					    <ol class="breadcrumb padding-left-0" style="margin-bottom: 0;">
					        <li><a>Voyage Sync Log List</a></li>
					    </ol>
					    <div class="search-container" style="width: 220px;">
					        <input type="text" st-search=""
					            class="form-control input-sm bg-white rounded padder"
					            placeholder="Search" style="width: 100%; height: 28px; font-size: 12px;">
					    </div>
					</div>
				<div class="sorting" style="text-align: right;">
					<button type="button" class="btn btn-success" style="margin: 10px;"
						ng-click="syncVoyage()">Safeen Voyage
					</button>
					<button type="button" class="btn btn-success" style="margin: 10px;"
						ng-click="syncVessel()">Safeen Vessel</button>
				</div>

				<div class="panel panel-default">

					<div class="panel-body float-left padding-0">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
								        <th class="sorting width_10" st-sort=voyage_id>Log Id</th>
										<th class="sorting width_10" st-sort=voyage_id>Voyage</th>
										<th class="sorting width_20" st-sort=status>Status</th>
										<th class="sorting width_20" st-sort=status>Status Id</th>
										<th class="sorting width_20" st-sort="description">Description</th>
										<th class="sorting width_20" st-sort="response_discription">Response Description</th>
										<th class="sorting width_20" st-sort="created_date">Created Date</th>
										

										<!-- <th class="text-center">Action</th> -->
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="VoyageSyncLogListBean in displayedCollection">
										
										<td class="sorting ">{{VoyageSyncLogListBean.logid}}</td>
										<td class="sorting ">{{VoyageSyncLogListBean.voyage_id}}</td>
										<td class="sorting ">{{VoyageSyncLogListBean.status}}</td>
										<td class="sorting ">{{VoyageSyncLogListBean.statusCode}}</td>
										<!-- <td class="sorting ">{{VoyageSyncLogListBean.description}}</td> -->
										<td style="text-align: start; vertical-align: text-bottom;"><button style="cursor: pointer; color: blue" id="infoButton" 									
									ng-click="DiscriptionDetails(VoyageSyncLogListBean.logid)"
									data-toggle="tooltip" data-original-title="Description" tooltip> <i class="fa fa-info"></i>
								</button></td>
										<td class="sorting ">{{VoyageSyncLogListBean.response_discription}}</td>
										<td class="sorting ">{{VoyageSyncLogListBean.created_date}}</td>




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
	</div>
</div>

<script type="text/ng-template" id="description">  
    <!-- Outer popup container with increased width -->
    <div class="wrapper-md" style="width: 100%; height: 100%; margin: auto; padding: 20px; background: #fff; border-radius: 8px; overflow: hidden;">
        <div class="panel-body padding-0">
            <div class="row">
                <div class="col-sm-12 col-md-12 col-lg-12">
                    <div style="overflow: auto; max-height: 60vh; width: 100%; border: 1px solid #ddd; padding: 10px;">
                        <!-- Add scrolling to the table container -->
                        <table class="table table-striped table-hover dataTable no-footer">
                            <thead class="dataTables-Main-Head">
                                <tr>
                                    <legend class="text-center" colspan="6">Description Info</legend>
                                </tr>
                            </thead>
                            <tbody class="dataTables-Main-Body">
                                <td title={{popupDescription}} ng-bind-html="popupDescription"></td>
                            </tbody>
                        </table>
                    </div>
                </div>
                <div class="col-sm-12 col-md-12 col-lg-12 text-center" style="margin-top: 20px;">        
                    <div class="form-actions m-b-none">          
                        <button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
                    </div>
                </div>
            </div>
        </div>
    </div>
</script>
