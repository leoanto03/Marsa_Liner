<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" novalidate >

				<div class="panel-body " data-st-table="displayedCollection"
					data-st-safe-src="rowCollection">
					<div class="widget-body no-padding ">
						<div class="table-responsive " data-ng-if="!isReport">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
                                        <th class=" sorting width_12" st-sort="auditInfo">Audit Info</th>
										<th class=" sorting width_12" st-sort="blNo">BL No</th>
										<th class="sorting width_12" st-sort="vessel">Vessel </th>
										<th class="sorting width_12" st-sort="voyage">Voyage</th>
										<th class="sorting width_12" st-sort="pol">POL</th>
										<th class="sorting width_12" st-sort="pod">POD</th>
												<th class="width_15" st-sort="sailingDt">Sailing Date</th>
										<th class="width_12" data-ng-repeat="headerStringList in dynamicHederList">{{headerStringList
											| uppercase}}</th>
										<th class=" sorting width_12" st-sort="invoiceNo">Invoice No</th>
										<th class="sorting width_12" st-sort="invoiceDt">Invoice Date</th>
										<th class="width_12" data-ng-repeat="headerStringList in dynamicHederInvList">{{headerStringList
											| uppercase}}</th>
										<th class="sorting width_12" st-sort="customerName">Customer</th>
										<th class="sorting width_12" st-sort="payerName">Payer</th>
										<th class="sorting width_12" st-sort="createdBy">Created By</th>
										<th class="sorting width_12" st-sort="createdDt">Created Date</th>
									</tr>
                    <tr>
                    
                     <th>
<input st-search="auditInfo" placeholder="Audit Info" class="input-sm form-control" type="search" />
</th>
 <th>
<input st-search="blNo" placeholder="BL No" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="vessel" placeholder="Vessel" class="input-sm form-control" type="search" style="
    width: 50px" />
</th>
<th>
<input st-search="voyage" placeholder="Voyage" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="pol" placeholder="POL" class="input-sm form-control" type="search" />
</th>

<th>
<input st-search="pod" placeholder="POD" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="sailingDt" placeholder="Sailing Date" class="input-sm form-control" type="search" />
</th> 
<th data-ng-repeat="i in dynamicHederList">
   <input st-search= "{{i}}" placeholder= "{{i}}" class="input-sm form-control" type="search" style="
    width: 50px;"/>        
           </th>
           <th>
<input st-search="invoiceNo" placeholder="Invoice Number" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="invoiceDt" placeholder="Invoice Date" class="input-sm form-control" type="search" />
</th>
<th data-ng-repeat="i in dynamicHederInvListWithi">
   <input st-search ="{{i}}" placeholder= "{{i}}" class="input-sm form-control" type="search" style="
    width: 50px"/>        
           </th>
<th>
<input st-search="customerName" placeholder="Customer" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="payerName" placeholder="Payer" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="createdBy" placeholder="Created By" class="input-sm form-control" type="search" />
</th>
<th>
<input st-search="createdDt" placeholder="Created Date" class="input-sm form-control" type="search" />
</th>

</tr>
								</thead>
								<tbody data-ng-repeat="data in displayedCollection ">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
                                       <td class=" width_12">{{ data.auditInfo}}</td>
										 <td class=" width_12">{{data.blNo}}</td>
												<td class="width_12">{{data.vessel}}</td>
														<td class="width_12">{{data.voyage}}</td>
										<td class="width_12">{{data.pol}}</td>
										<td class="width_12">{{data.pod}}</td>
											<td class="width_15">{{data.sailingDt}}</td> 
										<td class="width_12" data-ng-repeat="i in dynamicHederList">{{data[i]}}</td>
										<td class="width_12">{{data.invoiceNo}}</td>
										<td class="width_12">{{data.invoiceDt}}</td>
										<td class="width_12"
											data-ng-repeat="j in dynamicHederInvListWithi">{{data[j]}}</td>
										<td class="width_12">{{data.customerName}}</td>
										<td class="width_12">{{data.payerName}}</td>
										<td class="width_12">{{data.createdBy}}</td>
										<td class="width_12">{{data.createdDt}}</td>
									</tr>
								</tbody>
							</table>
					</div>
					<div class="table-responsive " data-ng-if="isReport">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
                                         <th class="sorting width_12"  st-sort="blNo">Audit Info</th>
										<th class="sorting width_12"  st-sort="blNo">BL No</th>
										<th class="sorting width_12" st-sort="loadingid">Loading No</th>
										<th data-ng-repeat="headerStringList in dynamicHederList">{{headerStringList
											| uppercase}}</th>
									</tr>
								</thead>
								<tbody data-ng-repeat="data in displayedCollection ">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
                                        <td class="width_12">{{data.auditInfo}}</td>
										<td class="width_12">{{data.blNo}}</td>
										<td class="width_12">{{data.loadingid}}</td>
										<td class="width_5" data-ng-repeat="i in dynamicHederList">{{data[i]}}</td>
									</tr>
								</tbody>
							</table>
					</div>


					<footer class="panel-footer">
						<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
					</footer>
				</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							 <button id="exportXl" class="btn btn-primary"
								data-ng-click="excel();" type="button">
								<i class="fa fa-print"></i> Export Excel
							</button> 
							<button class="btn btn-danger" data-ng-click="cancel()"
								type="button">
								<i class="fa fa-close"></i> Back To List
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
