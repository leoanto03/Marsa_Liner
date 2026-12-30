<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="panel-heading panel-heading-list  font-bold">
			<%@include file="/views/layout/panel-header.jsp"%>
		</div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"><label class="i-checks m-b-none">
									<input type="checkbox" name="post[]"> <i></i>
							</label></th>
							<th class="sorting width_10" st-sort="ccInvoiceNo">CC No</th>
							<th class="sorting width_10" st-sort="vendorName">Vessel</th>
							<th class="sorting width_30" st-sort="acctHeadCode">Voyage</th>
							<th class="sorting width_15" st-sort="provisionAmount">Provision
								Amount</th>
							<th class="sorting width_15" st-sort="actualAmount">Actual
								Amount</th>
							<th class="sorting width_10" st-sort="invoiceNo">GI No</th>
							<th class="sorting width_10" st-sort="files">Attachments</th>
							<th class="sorting width_10" st-sort="action">Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td class="text-left"><a
								ng-click="invoiceView(objTranslationItem.ccInvoiceNo)"> <span
									tooltip="{{objTranslationItem.ccInvoiceNo}}"
									class="tool-tip-span font-blue">{{objTranslationItem.ccInvoiceNo}}</span>
							</a></td>
							<td class="text-left">{{objTranslationItem.vesselCode}}</td>
							<td class="text-left">{{objTranslationItem.voyageCode}}</td>
							<td class="text-left">{{objTranslationItem.provisionAmount}}</td>
							<td class="text-left">{{objTranslationItem.actualAmount}}</td>
							<td class="text-left"
								ng-if="objTranslationItem.invoiceNo.includes('GGI')"><span><a
									ng-click="printGeneralInvoiceNo(objTranslationItem.invoiceNo)">
										<span class="tool-tip-span font-blue">{{objTranslationItem.invoiceNo}}</span>
								</a></span></td>
							<td class="text-left"
								ng-if="!objTranslationItem.invoiceNo.includes('GGI')">{{objTranslationItem.invoiceNo}}</td>
							<td>
								<div class=""
									ng-repeat="($index,filelist) in objTranslationItem.fileList">
									<a id="tbnewExport" style="display: none"
										href="coastalCommissionPath/{{objTranslationItem.ccInvoiceNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}"></a> {{$index+1}})<a
										href="coastalCommissionPath/{{objTranslationItem.ccInvoiceNo}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
								</div>
							</td>
							<td class=" td-actions text-center"><i
								class="fa  fa-eye text-success text"
								data-ng-click="invoiceView(objTranslationItem.ccInvoiceNo)"></i></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>