<style>
thead tr:first-child {
	    
	    color:###3# !important;
	    position:absolute !important;
	}
	tbody tr:first-child td{
		padding-top:35px !important;
	}
</style>

<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>

<div id="content">
	<!-- widget grid -->
	<section data-widget-grid id="widget-grid">
		<div class="row">
			<article class="col-sm-12">
				<div data-jarvis-widget id="standard-datatable-widget">
					<header>
						<span class="widget-icon"> <i class="fa fa-table"></i></span> <span><state-breadcrumbs></state-breadcrumbs>
						</span>
						<div class="widget-toolbar">
							<div>
								<span> <span class="button-icon" data-placement="bottom"
									data-reset-widgets rel="tooltip"
									title="<spring:message code='title.widget.reset'></spring:message>">
										<i class="fa fa-refresh"></i>
								</span>
								</span>
							</div>
						</div>
					</header>
     	<div role="content">
      		<div class="widget-body">
       			<form class="form-horizontal" name="itemCategoryAddForm" novalidate method="post">
        			<div class="row">
         				<div class="col-sm-12 col-md-12 col-lg-12">
          					<fieldset>
          					<div class="col-md-6">
           						
						            <div class="form-group">
						             	<label class="col-md-4 control-label"><spring:message code="label.itemcategory.name"></spring:message><spring:message code="label.asterisk.symbol"></spring:message></label>
						             	<div class="col-md-7">
						              		<input type="text" class="form-control input-sm" 
						               			name="categoryName" id="categoryName"
						               			data-ng-model="itemCategoryObj.categoryName"
						               			validation="required" friendly-name="Category Name" ng-blur="checkCatgeoryName(itemCategoryObj.categoryName)">
						             	</div>
						            </div>
						            <div class="form-group">
						             	<label class="col-md-4 control-label"> <spring:message code="label.itemcategory.categoryType"></spring:message><spring:message code="label.asterisk.symbol"></spring:message></label>
						             		<div class="col-md-7">
						             			<select class="form-control" name="categoryTypeId" id="categoryTypeId"
									               data-ng-model="itemCategoryObj.categoryTypeId" validation="required" friendly-name="Category Type"
									               data-ng-options="categoryTypeValues.categoryTypeId as categoryTypeValues.categoryTypeName  for categoryTypeValues in categoryList" >
									               <option value="" selected="selected">Select</option>
									            </select>
						             		</div>
						    </div>
						    </div>
			          	<div class="col-md-6">
			           			<div class="form-group">
					             	<label class="col-md-4 control-label"><spring:message code="label.itemcategory.parentCategory"></spring:message></label>
					             		<div class="col-md-7">
					             			<select class="form-control" name="<spring:message code="label.parentCategory"></spring:message>"
								               data-message-id="Parent Category" data-ng-model="itemCategoryObj.parentCategoryId" ng-change="getGrnAttributeValues(itemCategoryObj.parentCategoryId)"
								               data-validator="required" data-valid-method="submit" data-ng-options="parentCategoryValues.parentCategoryId as parentCategoryValues.parentCategoryName  for parentCategoryValues in parentCategoryList" >
								               <option value="" selected="selected">Select</option>
								            </select>
					             		</div>
						        </div>
						        <div class="form-group">
			             			<label class="col-md-4 control-label">Incoming Quality Check</label>
			             				<div class="col-md-7">
			              					<div class="checkbox">
			               						<label> <input type="checkbox" class="checkbox style-0"
			                						data-ng-model="itemCategoryObj.qualityCheck" data-ng-true-value="'Y'" data-ng-false-value="'N'">
			                				<span></span>
			               						</label>
			              					</div>
			             				</div>
			            		</div>
	           			</div>
	           			</fieldset>
	           			</div>
	           			
         		<tabset><br>
         			<tab heading="Accounting"><br>
         				<div class="col-sm-12 col-md-12 col-lg-12">
         					<div class="col-sm-6 col-md-6 col-lg-6">
         						<div class="form-group">
					             	<label class="col-md-4 control-label"> <spring:message code="label.itemcategory.salesTaxes"></spring:message><spring:message code="label.asterisk.symbol"></spring:message></label>
					             		<div class="col-md-7">
					             			<select class="form-control" name="salesTaxesId" id="salesTaxesId"
								               data-ng-model="itemCategoryObj.salesTaxesId" validation="required" friendly-name="Sales Taxes"
								               data-ng-options="saleTaxValues.salesTaxesId as saleTaxValues.salesTaxesName  for saleTaxValues in salesList" >
								               <option value="" selected="selected">Select</option>
								            </select>
					             		</div>
						        </div>
						        <div class="form-group">
					             	<label class="col-md-4 control-label">Income Account<spring:message code="label.asterisk.symbol"></spring:message></label>
					             		<div class="col-md-7">
					             			<select class="form-control" name="incomeAccountId" id="incomeAccountId"
								               data-ng-model="itemCategoryObj.incomeAccountId" validation="required" friendly-name="Income Account"
								               data-ng-options="incomeAccountValues.incomeAccountId as incomeAccountValues.incomeAccountName  for incomeAccountValues in incomeAccountList" >
								               <option value="" selected="selected">Select</option>
								            </select>
					             		</div>
						        </div>
         					</div>
         					<div class="col-sm-6 col-md-6 col-lg-6">
         						<div class="form-group">
					             	<label class="col-md-4 control-label"><spring:message code="label.itemcategory.purchaseTaxes"></spring:message><spring:message code="label.asterisk.symbol"></spring:message></label>
					             		<div class="col-md-7">
					             			<select class="form-control" name="purchaseTaxesId" id="purchaseTaxesId"
								               data-ng-model="itemCategoryObj.purchaseTaxesId" validation="required" friendly-name="Purchase Taxes"
								               data-ng-options="purchaseTaxValues.purchaseTaxesId as purchaseTaxValues.purchaseTaxesName  for purchaseTaxValues in purchaseList" >
								               <option value="" selected="selected">Select</option>
								            </select>
					             		</div>
						        </div>
						        <div class="form-group">
					             	<label class="col-md-4 control-label">Expense Account<spring:message code="label.asterisk.symbol"></spring:message></label>
				             		<div class="col-md-7">
				             			<select class="form-control" name="expenseAccountId" id="expenseAccountId"
							               data-ng-model="itemCategoryObj.expenseAccountId" validation="required" friendly-name="Expense Account"
							               data-ng-options="expenseAccountValues.expenseAccountId as expenseAccountValues.expenseAccountName  for expenseAccountValues in expenseAccountList" >
							               <option value="" selected="selected">Select</option>
							            </select>
				             		</div>
						        </div>
         					</div>
         				</div>
	        		</tab>
	        		<tab heading="Item Properties"><br>
        				<div id="content">
						 	<section data-widget-grid id="widget-grid">
						  		<div class="row">
						   			<article class="col-sm-12">
						    			<div data-jarvis-widget id="standard-datatable-widget">
									     <div role="content">
									      <div class="widget-body no-padding">
									       <div class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
									        	data-st-table="displayedCollectionItem"
									        	data-st-safe-src="rowCollectionItem">
									         <div class="padding-left-10 padding-top-5" id="AddOrRmveMeritbtn">
										           <button ng-click="addNewRow()" class="btn btn-sm btn-primary" tooltip="Add" ng-disabled="" type="button">
										            <i class="fa fa-plus"></i>
										           </button>
										           <button ng-click="removeRow()" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
										            <i class="fa  fa-trash-o"></i>
										           </button>
										      </div>
										      <div style=" height: 250px; overflow-y: auto;">
									        <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" role="grid" aria-describedby="dt_basic_info">
										         <thead class="dataTables-Main-Head">
										          <tr>
										           <th class="width_1 text-center table-heading">
										            <label class="i-checks m-b-none">
										             <input type="checkbox">
										             <i></i>
										            </label>
										           </th>
										           <th class="sorting width_5" st-sort="propName"><spring:message code="label.propname"></spring:message> </th>
										            <th class="sorting width_5" st-sort="propertyType"><spring:message code="label.property.type"></spring:message> </th>
										           <th class="sorting width_5" st-sort="propLength"><spring:message code="label.length"></spring:message> </th>
										           <th class="sorting width_5" st-sort="manditory"><spring:message code="label.is.manditory"></spring:message> </th>
										          </tr>
										         </thead>
										         <tbody class="dataTables-Main-Body">
										          <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="itemDetail in displayedCollectionItem">           
										          <td style="padding-left: 3%">
										           <label class="i-checks m-b-none">
										             <input type="checkbox" ng-model="itemDetail.isSelected">
										             <i></i>
										            </label></td>       
										           <td>{{itemDetail.propName}}</td>
										           <td>{{itemDetail.propertyTypeName}}</td>
										           <td>{{itemDetail.typeName}}</td>
										           <td data-ng-if="itemDetail.manditory=='t'">
											           <div class="checkbox">
											           	<label>
														  <input type="checkbox" checked="checked" disabled="disabled">
														<span></span>
														</label>
														</div>
										           </td>
										           <td data-ng-if="itemDetail.manditory!='t'">
										           		<div class="checkbox">
											           	<label class="i-checks">
														  <input type="checkbox" disabled="disabled">
															<i></i>
														</label>
														</div>
										           </td>
										          </tr>
										         </tbody>
										        </table>
										        </div>
									        <div class="dt-toolbar-footer" data-smart-include="views/layout/toolbar-footer.tpl"></div>
									       </div>
									      </div>
									      <!-- end widget content -->
									     </div>
									     <!-- end widget div -->
									    </div>
									    <!-- end widget -->
									   </article>
									   <!-- WIDGET END -->
									  </div>
						 	</section>
						</div>
	        		</tab>
	        		<tab heading="GRN Attribute"><br>
	        			<div class="col-sm-12 col-md-12 col-lg-12">
	        				<div class="col-sm-6 col-md-6 col-lg-6">
	        					<div class="form-group">
			             			<label class="col-md-4 control-label">Batch No</label>
			             				<div class="col-md-7">
			              					<div class="checkbox">
			               						<label> <input type="checkbox" class="checkbox style-0"
			                						data-ng-model="itemCategoryObj.batchNo" data-ng-true-value="'Y'" data-ng-false-value="'N'">
			                				<span></span>
			               						</label>
			              					</div>
			             				</div>
			            		</div>
			            		<div class="form-group">
			             			<label class="col-md-4 control-label">MRP</label>
			             				<div class="col-md-7">
			              					<div class="checkbox">
			               						<label> <input type="checkbox" class="checkbox style-0"
			                						data-ng-model="itemCategoryObj.mrp" data-ng-true-value="'Y'" data-ng-false-value="'N'">
			                				<span></span>
			               						</label>
			              					</div>
			             				</div>
			            		</div>
	        				</div>
	        				<div class="col-sm-6 col-md-6 col-lg-6">
	        					<div class="form-group">
			             			<label class="col-md-4 control-label">Expiry Date</label>
			             				<div class="col-md-7">
			              					<div class="checkbox">
			               						<label> <input type="checkbox" class="checkbox style-0"
			                						data-ng-model="itemCategoryObj.expiryDate" data-ng-true-value="'Y'" data-ng-false-value="'N'">
			                				<span></span>
			               						</label>
			              					</div>
			             				</div>
			            		</div>
			            		<div class="form-group">
			             			<label class="col-md-4 control-label">Manufacture Details</label>
			             				<div class="col-md-7">
			              					<div class="checkbox">
			               						<label> <input type="checkbox" class="checkbox style-0"
			                						data-ng-model="itemCategoryObj.manufactureDetails" data-ng-true-value="'Y'" data-ng-false-value="'N'">
			                				<span></span>
			               						</label>
			              					</div>
			             				</div>
			            		</div>
	        				</div>
	        			</div>
	        		</tab>
         		</tabset>
        	</div>
        <div class="form-actions">
         <div class="row">
          <div class="col-md-12">
           <button class="btn btn-success"
            ng-if="!isEdit" type="submit"
            ng-click="validate(itemCategoryAddForm,itemCategoryObj,itemDetail)">
            <i class="fa fa-save"></i>
            <spring:message code="label.save"></spring:message>
           </button>
           <button class="btn btn-success"
            ng-if="isEdit==true" type="submit"
            ng-click="validate(itemCategoryAddForm,itemCategoryObj,itemDetail)">
            <i class="fa fa-save"></i>
            <spring:message code="label.update"></spring:message>
           </button>
           <button class="btn btn-info ng-scope" type="submit"
            ng-click="reset(itemCategoryAddForm)" class="btn btn-success">
            <i class="fa fa-undo"></i>
            <spring:message code="label.reset"></spring:message>
           </button>
           <button class="btn btn-danger" type="button"
            class="btn btn-success" ng-click="cancelItem()">
            <i class="fa fa-close"></i>
            <spring:message code="label.cancel"></spring:message>
           </button>
          </div>
         </div>
        </div>
       </form>
      </div>
     </div>
    </div>
   </article>
  </div>
 </section>
</div>