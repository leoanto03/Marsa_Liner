<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<input type="hidden" value="F3783" id="form_code_id"> <input
			type="text" st-search=""
			class="form-control  input-sm p-tb-10 bg-white rounded padder"
			placeholder="Search" style="width: 226px; float: right;"> <br></br>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<div class="panel-body">
					<table
						class="table table-striped b-t b-light table-hover dataTable no-footer"
						style="border: 0px solid Red">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1" style="border: 0px solid Red"><label
									class="i-checks m-b-none"> <input type="checkbox"
										name="post[]"> <i></i>
								</label></th>
								<th class="sorting " st-sort="vesselCode">Vessel</th>
								<th class="sorting " st-sort="voyageCodeDtl">Voyage</th>
								<th class="sorting " st-sort="portCodeDtl">Port Code</th>
								<th class="sorting " st-sort="podCodeDtl">Pod Code</th>
								<th class="sorting " st-sort="provisionAmount">Provision
									Amount</th>
								<th class="sorting " st-sort="actualAmount">Actual Amount</th>
								<th class="sorting " st-sort="journalNo">Actual JV</th>
								<th class="sorting " st-sort="reversedJV">Reversed JV</th>
							</tr>
						</thead>
						<tbody>
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objItem in displayedCollection"
								class="bunker_type_cls">
								<td class="width_1"><label class="i-checks m-b-none">
										<input type="checkbox" name="post[]"> <i></i>
								</label></td>
								<td class="sorting width_10">{{objItem.vesselCode}}</td>
								<td class="sorting width_10">{{objItem.voyageCodeDtl}}</td>
								<td class="sorting width_12">{{objItem.portCodeDtl}}</td>
								<td class="sorting width_12">{{objItem.podCodeDtl}}</td>
								<td class="sorting width_14">{{objItem.provisionAmount}}</td>
								<td class="sorting width_10">{{objItem.actualAmount}}</td>
								<td class="sorting width_15">{{objItem.journalNo}}</td>
								<td class="sorting width_15">{{objItem.reversedJV}}</td>
							</tr>
							<tr x-ng-show="showEmptyLabel">
								<td colspan="6">No Records Found</td>
							</tr>
						</tbody>
					</table>
				</div>
				<footer class="panel-footer">
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-danger" ng-click="cancelConfirm()"
									type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
							</div>
						</div>
					</div>

					<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
				</footer>
			</div>
		</div>
	</div>
</div>
