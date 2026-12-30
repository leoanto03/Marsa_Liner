<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" ng-submit="search(reportBuilder)"
				name="Stackusageform" novalidate method="post">
							<div class="panel panel-default panel-default-list"
					st-table="displayedCollection" st-safe-src="rowCollection">
					
					<div class="panel-heading panel-heading-list padding-right-0 padding-left-0">

   <%-- <%@include file="/views/layout/panel-header.jsp"%> --%>
   <div class="panel-heading panel-heading-list padding-right-0 padding-left-0">
	 <div class="row  m-n">
	  <div class="col-md-4 padding-right-0 padding-left-0 header-with-breadcrumb font-bold" >
	   <state-breadcrumbs ng-hide="hideBreadcrumb"></state-breadcrumbs>
	   <!-- <p>
	   <button type="button" class="btn btn-success" data-ng-hide="started" data-ng-click="start()">Start Demo</button>
	   <button type="button" class="btn btn-danger" data-ng-show="started" data-ng-click="stop()">Stop Demo</button>
	  </p> -->
	  </div>
	  <div class="col-md-8 text-right padding-right-0">
	   <div class="row">
	    <div class="col-md-8 p-r-3">
	     <div class="btn btn-sm btn-info">
	      <span ng-click="changeFont(3)" class="inline-block padding-both-side-2">
	       <i class="fa fa-font"></i>
	      </span>
	      <span ng-click="changeFont(1)" class="inline-block padding-both-side-2">
	       <i class="fa fa-plus"></i>
	      </span>
	      <span ng-click="changeFont(2)" class="inline-block padding-both-side-2">
	       <i class="fa fa-minus"></i>
	      </span>
	     </div>
	      <button class="btn btn-sm btn-info" ng-click="refresh()">
	      <i class="icon-refresh"></i>
	     </button>
	     <security:authorize access="hasRole('${form_code}_${upload}')">
	     <button class="btn btn-sm btn-primary" ng-click="excel()" >
	      <span class="fa fa-upload"></span>
	     </button>
	     <a id="exportXl" stype="display:none"
href="filePath/STACK_COST_GFS.xlsx" download="STACK_COST_GFS.xlsx"></a>
	     </security:authorize>
	     <security:authorize access="hasRole('${form_code}_${add}')">
	     <button class="btn btn-sm btn-success" ng-click="add()" ng-hide="hideAddIcon">
	      <span class="fa fa-plus"></span>
	     </button>
	     </security:authorize>
	     
	      
	   	</div>
	    <div class="col-md-4  p-l-0 p-r-0">
	     <input type="text" st-search="" class="form-control input-sm p-tb-14 bg-white rounded padder" placeholder="Search">
	    </div>
	   </div>
	  </div>
	 </div>
	</div>
  </div><!-- /panel-heading -->


					<div class="panel-body">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										
										<th class="width_12" st-sort="stackCostId">StackCostId</th>
										<th class="width_12" st-sort="customer">Customer</th>
										<th class="width_12" st-sort="payer">Payer</th>
										<th class="width_12" st-sort="validfrom">Valid From</th>
										<th class="width_12" st-sort="validto">Valid To</th>
										<th class="width_12" st-sort="d20">D20</th>
										<th class="width_12" st-sort="d40">D40</th>
										<th class="width_12" st-sort="d45">D45</th>
										<th class="width_12" st-sort="m20">M20</th>
										<th class="width_12" st-sort="m40">M40</th>
										<th class="width_12" st-sort="m45">M45</th>
										<th class="width_12" st-sort="r20">R20</th>
										<th class="width_12" st-sort="r40">R40</th>
										<th class="width_12" st-sort="ri20">RI20</th>
										<th class="width_12" st-sort="ri40">RI40</th>
										<th class="width_12" st-sort="oog20">OOG20</th>
										<th class="width_12" st-sort="oog40">OOG40</th>
										<th class="width_12" st-sort="imco20">IMCO20</th>
										<th class="width_12" st-sort="imco40">IMCO40</th>
										
										<th class="width_12" st-sort="imco20">IMCO5120</th>
										<th class="width_12" st-sort="imco40">IMCO5140</th>

										<th class="width_12">Actions</th>

									</tr>
								</thead>
								<tbody ng-repeat="data in displayedCollection ">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">


										<td ng-if="data.deactive == 'f'" class="width_12"><span
											tooltip="{{data.stackCostId}}" class="tool-tip-span">
												{{data.stackCostId}}</span></td>
												<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span
											tooltip="{{data.stackCostId}}" class="tool-tip-span">
												{{data.stackCostId}}</span></td>
												
										<td  ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.customer}}"
											class="tool-tip-span"> {{data.customer}}</span></td>
											<td  ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.customer}}"
											class="tool-tip-span"> {{data.customer}}</span></td>
											
											<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.payer}}"
											class="tool-tip-span"> {{data.payer}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.payer}}"
											class="tool-tip-span"> {{data.payer}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.validfrom}}"
											class="tool-tip-span"> {{data.fromDate}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.validfrom}}"
											class="tool-tip-span"> {{data.fromDate}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.validto}}"
											class="tool-tip-span"> {{data.toDate}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.validto}}"
											class="tool-tip-span"> {{data.toDate}}</span></td>

										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.d20}}"
											class="tool-tip-span"> {{data.d20}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.d20}}"
											class="tool-tip-span"> {{data.d20}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.d40}}"
											class="tool-tip-span"> {{data.d40}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.d40}}"
											class="tool-tip-span"> {{data.d40}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.d45}}"
											class="tool-tip-span"> {{data.d45}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.d45}}"
											class="tool-tip-span"> {{data.d45}}</span></td>

										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.m20}}"
											class="tool-tip-span"> {{data.m20}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.m20}}"
											class="tool-tip-span"> {{data.m20}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.m40}}"
											class="tool-tip-span"> {{data.m40}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.m40}}"
											class="tool-tip-span"> {{data.m40}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.m45}}"
											class="tool-tip-span"> {{data.m45}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.m45}}"
											class="tool-tip-span"> {{data.m45}}</span></td>

										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.r20}}"
											class="tool-tip-span"> {{data.r20}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.r20}}"
											class="tool-tip-span"> {{data.r20}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.r40}}"
											class="tool-tip-span"> {{data.r40}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.r40}}"
											class="tool-tip-span"> {{data.r40}}</span></td>

										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.ri20}}"
											class="tool-tip-span"> {{data.ri20}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.ri20}}"
											class="tool-tip-span"> {{data.ri20}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.ri40}}"
											class="tool-tip-span"> {{data.ri40}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.ri40}}"
											class="tool-tip-span"> {{data.ri40}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.oog20}}"
											class="tool-tip-span"> {{data.oog20}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.oog20}}"
											class="tool-tip-span"> {{data.oog20}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.oog40}}"
											class="tool-tip-span"> {{data.oog40}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.oog40}}"
											class="tool-tip-span"> {{data.oog40}}</span></td>
											
									    <td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.imco20}}"
											class="tool-tip-span"> {{data.imco20}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.imco20}}"
											class="tool-tip-span"> {{data.imco20}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.imco40}}"
											class="tool-tip-span"> {{data.imco40}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.imco40}}"
											class="tool-tip-span"> {{data.imco40}}</span></td>
											

										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.imco5120}}"
											class="tool-tip-span"> {{data.imco5120}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.imco5120}}"
											class="tool-tip-span"> {{data.imco5120}}</span></td>
											
										<td ng-if="data.deactive == 'f'" class="width_12"><span tooltip="{{data.imco5140}}"
											class="tool-tip-span"> {{data.imco5140}}</span></td>
											<td ng-if="data.deactive == 't'" class="width_12" style="color:#FF0000;"><span tooltip="{{data.imco5140}}"
											class="tool-tip-span"> {{data.imco5140}}</span></td>


										<td class="td-actions text-center">
										<security:authorize access="hasRole('${form_code}_${modify}')">
										<span> <i
												class="fa  fa-pencil text-success text" ng-if="data.deactive == 'f'"
												data-ng-click="editStockList(data.stackCostId)"></i>
										</span>
										</security:authorize>
										  <security:authorize access="hasRole('${form_code}_${delete}')">
										 <span> <i class="fa fa-trash-o text-danger-dker text" ng-if="data.deactive == 'f'"
												data-ng-click="deleteRow(data.stackCostId)"></i>
										</span>
										</security:authorize>
										  <security:authorize access="hasRole('${form_code}_${delete}')">
         <span data-toggle="tooltip" title="Invalid" class="text-right" style="margin-left: 10px;" ng-if="data.deactive == 'f'">
          <i class="fa fa-exclamation-circle text-danger-dker text" data-ng-click="deActivate(data.stackCostId)" tooltip="DeActivate"></i>
         </span>
        </security:authorize>
										
										  <security:authorize access="hasRole('${form_code}_${modify}')">
        <span data-toggle="tooltip" title="Save As" class="text-right" style="margin-left: 10px;">
         <i class="fa fa-floppy-o text-info-dker text" data-ng-click="copyRow(data.stackCostId)" ></i>
        </span>
        </security:authorize>
										</td>
										
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<script type="text/ng-template" id="popUpDeActivateStack">
<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-heading font-bold">CONFIRMATION</div>
  <div class="panel-body">
   <div>Do you want to DeActivate Stack - {{ bean.stackCostId  }}</div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="confirm()">
       <i class="fa fa-check"></i>
       Yes
      </button>
      <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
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