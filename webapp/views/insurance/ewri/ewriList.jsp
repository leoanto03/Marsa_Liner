<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<div class="panel-body">
			<div class="row">
				<div class="table-responsive">
					<table
						class="table table-striped table-bordered table-hover dataTable no-footer"
						role="grid" style="width: 100%;">
						<thead>
							<tr role="row">
								<th rowspan=2 class="text-center">Period</th>
								<th rowspan=2 class="text-center">Vessel</th>
								<th rowspan=2 class="text-center">Hull Value</th>
								<th rowspan=2 class="text-center">Increased Value</th>
								<th   class="text-center">LOH Value</th>
								<th colspan=1 class="text-center">Pr. Hull</th>
<!-- 								<th rowspan=2 class="text-center">0.5% Issuance Fee</th> -->
<!-- 								<th rowspan=2 class="text-center">Total Premium (H&M + IV) -->
<!-- 									+ .5% Issuance Fee</th> -->
								<th  class="text-center">Pr. IV</th>
								<th   class="text-center">Pr. LOH</th>
								<th   class="text-center">NCB</th>
								<th rowspan=2 class="text-center">GRAND TOTAL</th>
								<th rowspan=2 class="text-center">Actions</th>
								<!-- 								<th rowspan=2 class="text-center">Deductibles (CL 12)</th> -->
								<!-- 								<th rowspan=2 class="text-center">MDAD</th> -->
							</tr>

							<tr>
<!-- 								<th class="text-center">Value</th> -->
<!-- 								<th class="text-center">IV</th> -->
<!-- 								<th class="text-center">W/Risk</th> -->
<!-- 								<th class="text-center">Value</th> -->
<!-- 								<th class="text-center">IV</th> -->
<!-- 								<th class="text-center">War Risk</th> -->
<!-- 								<th class="text-center">0.5% Issuance Fee</th> -->
<!-- 								<th class="text-center">Total (War)</th> -->
							</tr>
						</thead>
						<tbody>
							<tr data-ng-repeat="hmApprovalObj in displayedCollection">
								<td>{{hmApprovalObj.fromDate}} <span class="text-center">to</span>
									{{hmApprovalObj.toDate}}
								</td>
								<td>{{hmApprovalObj.vesselName}}</td>
								<td class="text-center">{{hmApprovalObj.values | number:2}}</td>
								<td class="text-center">{{hmApprovalObj.increasedValue |
									number:2}}</td>
								<td class="text-center">{{hmApprovalObj.lohValue |
									number:2}}</td>
<!-- 								<td class="text-right">{{hmApprovalObj.rateIncreasedValue | -->
<!-- 									number:2}}</td> -->
<!-- 								<td class="text-right">{{hmApprovalObj.rateWarRisk | -->
<!-- 									number:2}}</td> -->
								<td class="text-center">{{hmApprovalObj.premiumValue |
									number:2}}</td>
								<td class="text-center">{{hmApprovalObj.premiumIncreasedValue
									| number:2}}</td>
								<td class="text-center">{{hmApprovalObj.premiumWarRisk |
									number:2}}</td>
								<td class="text-center">{{hmApprovalObj.ncb |
									number:2}}</td>
<!-- 								<td class="text-right">{{hmApprovalObj.premiumWarRisk | -->
<!-- 									number:2}}</td> -->
<!-- 								<td class="text-right">{{hmApprovalObj.warIssuance | -->
<!-- 									number:2}}</td> -->
<!-- 								<td class="text-right">{{hmApprovalObj.totalWar | -->
<!-- 									number:2}}</td> -->
								<td class="text-center">{{hmApprovalObj.total  | number:2}}</td>
								<td class=" td-actions text-center">
									<security:authorize access="!hasRole('${form_code}_${edit}')">
										<span> <i class="fa  fa-pencil text-success text"
											data-ng-click="editRow(hmApprovalObj,$index)"></i>
										</span>
									</security:authorize>  
									 <security:authorize
										access="hasRole('${form_code}_${delete}')">
										<span> <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deleteRow(hmApprovalObj,$index)"></i>
										</span>
									</security:authorize>
								</td>
								<!-- 								<td class="text-right">{{hmApprovalObj.deductibles | -->
								<!-- 									number:2}}</td> -->
								<!-- 								<td class="text-right">{{hmApprovalObj.mdad | number:2}}</td> -->
							</tr>
							<!-- 							<tr> -->
							<!-- 								<td colspan=2 align="right"><strong>Total</strong></td> -->
							<!-- 								<td class="text-right"><strong>{{totalValue | -->
							<!-- 										number:2}}</strong></td> -->
							<!-- 								<td class="text-right"><strong>{{totalIncValue | -->
							<!-- 										number:2}}</strong></td> -->
							<!-- 								<td colspan=4 class="text-right"><strong>{{totPremValue -->
							<!-- 										| number:2}}</strong></td> -->
							<!-- 								<td class="text-right"><strong>{{totPremIValue | -->
							<!-- 										number:2}}</strong></td> -->
							<!-- 								<td class="text-right"><strong>{{totIssuanceFee | -->
							<!-- 										number:2}}</strong></td> -->
							<!-- 								<td class="text-right"><strong>{{totPreIssuanceFee -->
							<!-- 										| number:2}}</strong></td> -->
							<!-- 								<td class="text-right"><strong>{{totPremWarRisk | -->
							<!-- 										number:2}}</strong></td> -->
							<!-- 								<td class="text-right"><strong>{{totPremIssuWarRisk -->
							<!-- 										| number:2}}</strong></td> -->
							<!-- 								<td class="text-right"><strong>{{totWar | -->
							<!-- 										number:2}}</strong></td> -->
							<!-- 								<td class="text-right"><strong>{{grandTot | -->
							<!-- 										number:2}}</strong></td> -->
							<!-- 							</tr> -->
						</tbody>

					</table>
				</div>
			</div>
		</div>
		<!-- wrapper-md -->
	</div>
	<!-- Panel Body close -->
</div>
