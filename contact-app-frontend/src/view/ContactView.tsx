import { deleteContact, type Contact } from '../api/contacts';
import { useMutation, useQueryClient } from '@tanstack/react-query';
import ButtonGroup from '../util/ButtonGroup.tsx';
import { Pencil, Trash2 } from 'lucide-react';

type Props = {
	contact: Contact;
	onEdit: () => void;
	menuOpen: boolean;
	onToggleMenu: () => void;
	onCloseMenu: () => void;
};

function ContactView({ contact, onEdit, menuOpen, onToggleMenu, onCloseMenu }: Props) {
	const queryClient = useQueryClient();
	const useDeleteContact = useMutation({
		mutationFn: (id: number) => deleteContact(id),
		onSuccess: () => queryClient.invalidateQueries({ queryKey: ['contacts'] }),
	});

	const monogram = contact.name
		.split(' ')
		.map((word) => word[0])
		.join('');

	return (
		<div onClick={(e) => e.stopPropagation()} className={'flex items-center justify-between'}>
			<div className={'flex items-center gap-4'}>
				<div className={'h-12 w-12 overflow-hidden rounded-full bg-neutral-800'}>
					{contact.imageKey ? (
						<img className={'h-full w-full object-cover'} src={'/images/' + contact.imageKey} alt="Preview" />
					) : (
						<div className={'flex h-full w-full items-center justify-center text-xs text-neutral-300'}>{monogram}</div>
					)}
				</div>
				<div>
					<h3>{contact.name}</h3>
					<p className={'message'}>{contact.phone}</p>
				</div>
			</div>
			<ButtonGroup open={menuOpen} onToggle={onToggleMenu}>
				<button
					onClick={() => {
						onEdit();
						onCloseMenu();
					}}
					className={'flex cursor-pointer items-center gap-4 rounded-t-xl bg-neutral-800 p-4 hover:bg-neutral-700'}
				>
					<Pencil className={'hover:text-neutral-300'} />
					<span className={'max-md:hidden'}>Edit</span>
				</button>
				<button
					onClick={() => {
						useDeleteContact.mutate(contact.id);
						onCloseMenu();
					}}
					className={'flex cursor-pointer items-center gap-4 rounded-b-xl bg-neutral-800 p-4 hover:bg-neutral-700'}
				>
					<Trash2 />
					<span className={'max-md:hidden'}>Delete</span>
				</button>
			</ButtonGroup>
		</div>
	);
}

export default ContactView;
