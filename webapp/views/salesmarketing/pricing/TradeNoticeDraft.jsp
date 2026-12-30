<style>
.multiselect {
	width: 244px !important
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<html >

  <head>  
    <script type="text/javascript" src="js/vendor/ng-ckeditor/ckeditor.js"></script>
   <script src="js/app/general/directives/smartCkEditor.js"></script>
<script>
 
    
    CKEDITOR.replace( 'editor1' );

  
</script>
  </head>

  <body>
 


	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
		<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>	 
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default">
		<div class="panel-heading font-bold">TRADE NOTICE DRAFT
		<div class="col-md-12 ">
		<security:authorize access="hasRole('${form_code}_${approve}')">
 						<button class="btn btn-success" style = "margin-left: 81%;margin-top: -43px; background-color:blue;" type="button"
							data-ng-click="draftList()">
							<i class="fa fa-cancel"></i> PENDING APPROVAL LIST
						</button>
						</security:authorize>
 					</div>
		
		</div>
		
		<div class="panel-body form-horizontal">
			<div class="row book-widget-row">
			
			<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">CUST CATEGORY</label>
							<div class="col-md-6">
 								   <select ng-model="custcategory" multiple="multiple" id="custcategory_id"
										name="custcategory_id"
										ng-options="option.id as option.text for option in custCategoryList">
									</select>
								   
							</div>
							
						</div>
					  
					</fieldset>
				</div>
			
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label">CUSTOMER</label>
							<div class="col-md-6">
															   <select ng-model="customer" multiple="multiple" id="customer_id"
										name="customer_id"
										ng-options="option.id as option.text for option in mloList">
									</select>
								   
							</div>
						</div>
					  
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">EMAIL ID<span style="color: red;">*</span></label>
								<div class="col-md-6">
									<input type="text" data-ng-model="emailService.emailId" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								</div>
							</div>
						</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
							<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Subject<span style="color: red;">*</span></label>
								<div class="col-md-6">
									<input type="text" data-ng-model="emailService.subject" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								</div>
							</div>
							</fieldset>
							</div>
			</div><br>
				<div class="row book-widget-row">
			<div class="col-sm-12 col-md-2 col-lg-2">
			</div>
			<div class="col-sm-12 col-md-8 col-lg-8">
		        			<label class="col-md-2 control-label"> Mail Content<span style="color: red;">*</span> </label>
		        				<div class="col-md-9" >
		        					<div class="btn-toolbar" data-role="editor-option" data-target="#editor">
				                			<!-- <textarea data-smart-ck-editor class="form-control input-sm" name="details" id="details" data-ng-model="manageEvent.details" data-message-id="details" ></textarea> -->
				                			
				                			<textarea cols="100" id="editor1" name="editor1" rows="20" data-ng-model="emailService.mailcontent" data-message-id="mailcontent"></textarea>
				                			<br>			
									</div>
		        				</div>
		        				</div>
		        				<div class="col-sm-12 col-md-2 col-lg-2">
			</div>
		        	</div>		 
			<div align="center">
				<div class="row panel-body">
					<div class="col-md-12 ">
						<button class="btn btn-success" type="button"
							data-ng-click="draft()">
							<i class="fa fa-save"></i> DRAFT
						</button>
					  
					</div>
				</div>
			</div>
			
			  <!-- <div align="center">
				<div class="row panel-body">
					<div class="col-md-12 ">
					
						<button class="btn btn-success" type="button"
							data-ng-click="draftList()">
							<i class="fa fa-save"></i> PENDING APPROVAL LIST
						</button>
						
					  
					</div>
				</div>
			</div>  --> 
		</div>
	</div>
	
</div>
 <div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Trade Notice</a>
    </li>
   </ol>
  </div>
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="widget-body no-padding ">
    <div class="table-responsive ">
     <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="width_10" st-sort="customer">Customer</th>
        <th class="width_10" st-sort="custcategory">Category</th>
        <th class="width_10" st-sort="mailId">Mail Id</th>
        <th class="width_10" st-sort="sentBy">Sent By</th> 
       </tr>
      </thead>
      <tbody ng-repeat="objPorttariffItem in displayedCollection ">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.customer}}" class="tool-tip-span"> {{objPorttariffItem.customer}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.custcategory}}" class="tool-tip-span"> {{objPorttariffItem.custcategory}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.emailId}}" class="tool-tip-span"> {{objPorttariffItem.emailId}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.sentBy}}" class="tool-tip-span">{{objPorttariffItem.sentBy}}</span>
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
 </div>

</div>
  </body>

</html>